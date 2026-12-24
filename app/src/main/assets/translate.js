/*
 * Copyright © 2026 Bangla Browser (Mamun015)
 *
 * This Source Code Form is subject to the terms of the Mozilla Public
 * License, v. 2.0. If a copy of the MPL was not distributed with this
 * file, You can obtain one at https://mozilla.org/MPL/2.0/.
 */

/* বাংলা ব্রাউজার — উন্নত স্বয়ংক্রিয় বাংলা অনুবাদ ইঞ্জিন।
   ইংরেজি ও অন্যান্য ভাষার যেকোনো ওয়েবপেজ নিজে থেকেই সাবলীল বাংলায় অনুবাদ হয়। */
(function () {
  if (window.__bbTrOn) return;
  window.__bbTrOn = 1;

  var C = window.__bbTrCfg || {};
  var TL = String(C.tl || 'bn');
  var AUTO = (C.auto === undefined) ? true : !!C.auto;
  var TNAME = String(C.name || 'বাংলা');

  var BN_DIGITS = ['০', '১', '২', '৩', '৪', '৫', '৬', '৭', '৮', '৯'];
  function bnNum(n) {
    return String(n).replace(/[0-9]/g, function (d) { return BN_DIGITS[+d]; });
  }

  function apiUrl(tl) {
    return 'https://translate.googleapis.com/translate_a/single' +
           '?client=gtx&dt=t&sl=auto&tl=' + encodeURIComponent(tl || TL) + '&q=';
  }

  var MAX_CHARS = 1600;
  var WORKERS = 4;
  var MAX_BATCHES = 500;
  var SEP = '\n[[~]]\n';

  var SKIP = {
    SCRIPT: 1, STYLE: 1, NOSCRIPT: 1, CODE: 1, PRE: 1, KBD: 1, SAMP: 1,
    TEXTAREA: 1, INPUT: 1, SELECT: 1, OPTION: 1, IFRAME: 1, CANVAS: 1,
    SVG: 1, VIDEO: 1, AUDIO: 1, MATH: 1, VAR: 1
  };

  var seen = 0, done = 0, failed = 0;
  var stopped = false, translating = false, translated = false;
  var totalBatches = 0, doneBatches = 0, shownPercent = -1;
  var origTitle = null;

  /* ------------------------------------------------------ ফ্লোটিং পিল */

  var pill = null, pillTimer = null;

  function clearTimers() {
    if (pillTimer) { clearTimeout(pillTimer); pillTimer = null; }
  }

  function showPill(text, actionLabel, onAction, closable) {
    clearTimers();
    if (!document.body && !document.documentElement) return;
    if (!pill) {
      pill = document.createElement('div');
      pill.setAttribute('data-bb-no', '1');
      pill.setAttribute('translate', 'no');
      pill.style.cssText = 'position:fixed;left:12px;bottom:80px;z-index:2147483647;' +
        'display:flex;align-items:center;max-width:86vw;' +
        'background:linear-gradient(135deg,#006A4E,#004D38);color:#fff;' +
        'border:1px solid rgba(255,255,255,.22);border-left:3.5px solid #F42A41;' +
        'font:600 12.5px/1.3 "Hind Siliguri","Noto Sans Bengali",sans-serif;' +
        'padding:8px 10px 8px 13px;border-radius:999px;' +
        'box-shadow:0 8px 24px rgba(0,40,28,.36)';
      (document.body || document.documentElement).appendChild(pill);
    }
    pill.innerHTML = '';
    pill.style.display = 'flex';

    var t = document.createElement('span');
    t.textContent = text;
    pill.appendChild(t);

    if (actionLabel) {
      var b = document.createElement('button');
      b.type = 'button';
      b.setAttribute('data-bb-no', '1');
      b.textContent = actionLabel;
      b.style.cssText = 'border:0;margin-left:8px;background:rgba(255,255,255,.22);' +
        'color:#fff;font:700 12px "Hind Siliguri","Noto Sans Bengali",sans-serif;' +
        'padding:5px 11px;border-radius:999px';
      b.onclick = function (e) {
        e.preventDefault();
        e.stopPropagation();
        if (onAction) onAction();
      };
      pill.appendChild(b);
    }

    if (closable) {
      var x = document.createElement('button');
      x.type = 'button';
      x.setAttribute('data-bb-no', '1');
      x.textContent = '✕';
      x.style.cssText = 'border:0;margin-left:6px;background:transparent;color:#fff;' +
        'font:700 13px sans-serif;padding:4px 6px;border-radius:999px';
      x.onclick = function (e) {
        e.preventDefault();
        e.stopPropagation();
        hidePill(0);
      };
      pill.appendChild(x);
    }
  }

  function hidePill(delay) {
    if (!pill) return;
    clearTimers();
    var p = pill;
    var fn = function () {
      if (p && p.parentNode) p.parentNode.removeChild(p);
      if (pill === p) pill = null;
    };
    if (!delay) { fn(); return; }
    pillTimer = setTimeout(fn, delay);
  }

  /* ------------------------------------------------------ ভাষা শনাক্তকরণ */

  function metaLang() {
    var ms = document.getElementsByTagName('meta');
    for (var i = 0; i < ms.length; i++) {
      var key = (ms[i].getAttribute('http-equiv') || ms[i].getAttribute('name') || '')
        .toLowerCase();
      if (key === 'content-language' || key === 'language') {
        var v = (ms[i].getAttribute('content') || '').toLowerCase();
        if (v) return v;
      }
    }
    return '';
  }

  function base(code) {
    if (!code) return '';
    var c = String(code).toLowerCase().split(/[-_]/)[0].replace(/[^a-z]/g, '');
    if (c === 'iw') c = 'he';
    if (c === 'in') c = 'id';
    if (c === 'jw') c = 'jv';
    if (c === 'ji') c = 'yi';
    return c;
  }

  function sameLang(a, b) {
    return !!a && !!b && base(a) === base(b);
  }

  function detect() {
    var declared = base(document.documentElement.getAttribute('lang') || metaLang());
    var sample = '';
    try {
      var body = document.body;
      sample = body ? (body.innerText || body.textContent || '') : '';
    } catch (e) { }
    sample = sample.slice(0, 4000);

    var latin = 0, bengali = 0, other = 0;
    for (var i = 0; i < sample.length; i++) {
      var c = sample.charCodeAt(i);
      if (c < 9) continue;
      if ((c >= 65 && c <= 90) || (c >= 97 && c <= 122) || (c >= 0xC0 && c <= 0x24F)) latin++;
      else if (c >= 0x0980 && c <= 0x09FF) bengali++;
      else if (c > 0x02FF && c !== 0x200C && c !== 0x200D && c !== 0x2013 && c !== 0x2014 && c !== 0x2018 && c !== 0x2019 && c !== 0x201C && c !== 0x201D && c !== 0x2026) other++;
    }

    var alreadyTarget = false;
    if (base(TL) === 'bn') {
      // পেজের মূল লেখা যদি বাংলায় থাকে তবেই অনুবাদ এড়িয়ে যাব
      if (bengali > 40 && bengali >= (latin + other) * 1.4) alreadyTarget = true;
      else if (declared === 'bn' && latin < 60 && other < 40) alreadyTarget = true;
    } else if (sameLang(declared, TL)) {
      alreadyTarget = true;
    }

    return {
      declared: declared,
      latin: latin,
      bengali: bengali,
      other: other,
      hasTranslatableText: (latin + other + (base(TL) === 'bn' ? 0 : bengali)) >= 8,
      alreadyTarget: alreadyTarget
    };
  }

  /* ------------------------------------------------------ টেক্সট সংগ্রহ */

  function needsTranslation(s) {
    if (!s || s.length < 2 || s.length > 4000) return false;
    // শুধু সংখ্যা বা চিহ্ন বাদ
    if (!/[A-Za-z\u00C0-\u024F\u0370-\uFFFF]/.test(s)) return false;
    // URL বা ইমেইল বাদ
    if (/^(https?:\/\/|www\.|mailto:|\S+@\S+\.\S+)/i.test(s)) return false;
    // বাংলায় অনুবাদ করার সময় ইতিমধ্যেই শুধু বাংলা লেখা বাদ দাও
    if (base(TL) === 'bn') {
      var hasForeign = /[A-Za-z\u00C0-\u024F\u0370-\u097F\u0A00-\uFFFF]/.test(s);
      if (!hasForeign) return false;
    }
    return true;
  }

  function skipped(node) {
    var p = node.parentNode;
    if (!p || p.nodeType !== 1) return true;
    if (SKIP[p.nodeName.toUpperCase()]) return true;
    if (p.isContentEditable) return true;
    if (p.getAttribute && p.getAttribute('data-bb-no')) return true;
    if (p.closest && p.closest('[translate="no"],[data-bb-no],pre,code,.notranslate')) return true;
    return false;
  }

  function collect(root, out) {
    if (!root) return out;
    var walk = document.createTreeWalker(root, NodeFilter.SHOW_TEXT, null, false);
    var n = walk.nextNode();
    while (n) {
      if (!n.__bbSeen && !skipped(n)) {
        var s = (n.nodeValue || '').replace(/\s+/g, ' ').trim();
        if (needsTranslation(s)) {
          n.__bbSeen = 1;
          out.push(n);
        }
      }
      n = walk.nextNode();
    }
    return out;
  }

  /* ------------------------------------------------------ অনুবাদ অনুরোধ */

  function parseRaw(body) {
    var d = JSON.parse(body);
    var segs = d && d[0];
    if (!segs || !segs.length) throw new Error('shape');
    var flat = '';
    for (var i = 0; i < segs.length; i++) flat += (segs[i][0] || '');
    return flat;
  }

  var bridged = false;

  function viaBridge(url) {
    if (!(window.BBTranslate && window.BBTranslate.get)) throw new Error('no bridge');
    var body = window.BBTranslate.get(url);
    if (!body) throw new Error('bridge empty');
    return parseRaw(body);
  }

  function requestTranslate(text) {
    var url = apiUrl(TL) + encodeURIComponent(text);
    if (bridged) {
      return new Promise(function (resolve, reject) {
        try { resolve(viaBridge(url)); }
        catch (e) { reject(e); }
      });
    }
    return fetch(url, { credentials: 'omit' })
      .then(function (r) {
        if (!r.ok) throw new Error('http ' + r.status);
        return r.text();
      })
      .then(parseRaw)
      .catch(function () {
        bridged = true;
        return viaBridge(url);
      });
  }

  function splitResult(res, expectedCount) {
    // নিরাপদ ডিলিমিটার দিয়ে ভাগ করা
    var parts = res.split(/\s*\[\[\s*~\s*\]\]\s*/);
    if (parts.length === expectedCount) return parts;
    // ফলব্যাক: লাইন অনুযায়ী ভাগ
    var byLine = res.split('\n').map(function (x) { return x.trim(); }).filter(function (x) { return x.length > 0; });
    if (byLine.length === expectedCount) return byLine;
    return null;
  }

  function batches(nodes) {
    var list = [], cur = [], curText = [], len = 0;
    for (var i = 0; i < nodes.length; i++) {
      var s = (nodes[i].nodeValue || '').replace(/\s+/g, ' ').trim();
      if (!s) continue;
      if (cur.length && len + s.length + SEP.length > MAX_CHARS) {
        list.push({ nodes: cur, texts: curText });
        cur = []; curText = []; len = 0;
      }
      cur.push(nodes[i]);
      curText.push(s);
      len += s.length + SEP.length;
    }
    if (cur.length) list.push({ nodes: cur, texts: curText });
    return list;
  }

  function applyText(node, translatedText) {
    if (!node || !node.parentNode) return;
    var src = node.nodeValue || '';
    var lead = (/^\s*/.exec(src) || [''])[0];
    var trail = (/\s*$/.exec(src) || [''])[0];
    if (node.__bbOrig === undefined) node.__bbOrig = src;
    var clean = String(translatedText || '').trim();
    if (clean) {
      node.nodeValue = lead + clean + trail;
      done += 1;
    }
  }

  function progress() {
    if (!totalBatches) return;
    var p = Math.min(99, Math.round(doneBatches * 100 / totalBatches));
    if (p === shownPercent) return;
    shownPercent = p;
    showPill(TNAME + 'য় অনুবাদ হচ্ছে… ' + bnNum(p) + '%');
  }

  function applyBatch(b) {
    var payload = b.texts.join(SEP);
    return requestTranslate(payload).then(function (res) {
      var parts = splitResult(res, b.nodes.length);
      if (parts) {
        for (var i = 0; i < b.nodes.length; i++) applyText(b.nodes[i], parts[i]);
        return;
      }
      // লাইন সংখ্যা না মিললে ছোট গ্রুপে (এককভাবে) পুনরায় অনুবাদ — কোনো লাইন বাদ পড়বে না
      if (b.nodes.length === 1) {
        applyText(b.nodes[0], res);
        return;
      }
      var seq = Promise.resolve();
      b.nodes.forEach(function (node, idx) {
        seq = seq.then(function () {
          return requestTranslate(b.texts[idx]).then(function (single) {
            applyText(node, single);
          }).catch(function () { });
        });
      });
      return seq;
    }).catch(function () {
      failed += 1;
      if (failed > 10) stopped = true;
    }).then(function () {
      doneBatches += 1;
      progress();
    });
  }

  function translateTitle() {
    if (!document.title || origTitle !== null) return;
    var t = document.title.trim();
    if (!needsTranslation(t)) return;
    origTitle = t;
    requestTranslate(t).then(function (res) {
      if (res && res.trim() && translated) document.title = res.trim();
    }).catch(function () { });
  }

  function run(root) {
    var nodes = collect(root || document.body, []);
    var left = MAX_BATCHES - seen;
    if (left <= 0) return Promise.resolve(false);
    var list = batches(nodes).slice(0, left);
    if (!list.length) return Promise.resolve(false);
    seen += list.length;
    totalBatches += list.length;

    var idx = 0;
    function worker() {
      if (stopped || idx >= list.length) return Promise.resolve();
      var b = list[idx++];
      return applyBatch(b).then(worker);
    }
    var all = [];
    for (var w = 0; w < WORKERS; w++) all.push(worker());
    return Promise.all(all).then(function () { return true; });
  }

  function translateAll() {
    if (translating) return;
    var now = window.__bbTrCfg || {};
    if (now.tl) TL = String(now.tl);
    if (now.name) TNAME = String(now.name);
    translating = true;
    translated = false;
    stopped = false;
    shownPercent = -1;
    showPill(TNAME + 'য় অনুবাদ হচ্ছে… ০%');
    run(document.body).then(function (ran) {
      translating = false;
      if (!ran && done === 0) {
        showPill('অনুবাদ করার মতো লেখা নেই');
        hidePill(2500);
        return;
      }
      translated = done > 0;
      if (translated) {
        translateTitle();
        showPill('✓ ' + TNAME + 'য় অনূদিত', 'মূল পেজ', untranslate, true);
        pillTimer = setTimeout(function () { hidePill(0); }, 7500);
        watchChanges();
      } else {
        showPill('অনুবাদ করা যায়নি', 'আবার চেষ্টা', translateAll, true);
      }
    });
  }

  function untranslate() {
    if (document.body) {
      var walk = document.createTreeWalker(document.body, NodeFilter.SHOW_TEXT, null, false);
      var n = walk.nextNode();
      while (n) {
        if (n.__bbOrig !== undefined) {
          n.nodeValue = n.__bbOrig;
          n.__bbOrig = undefined;
          n.__bbSeen = 0;
        }
        n = walk.nextNode();
      }
    }
    if (origTitle !== null) {
      document.title = origTitle;
      origTitle = null;
    }
    translated = false;
    translating = false;
    stopped = false;
    seen = 0; done = 0; failed = 0; totalBatches = 0; doneBatches = 0;
    hidePill(0);
    return true;
  }

  /* ------------------------------------------------------ ডাইনামিক কনটেন্ট (স্ক্রল ও SPA) */

  var timer = null, watched = false, lastHref = location.href;

  function schedule(delay) {
    if (!translated || timer) return;
    timer = setTimeout(function () {
      timer = null;
      if (translated) run(document.body);
    }, delay || 650);
  }

  function watchChanges() {
    if (watched || !window.MutationObserver || !document.body) return;
    watched = true;
    try {
      new MutationObserver(function (records) {
        for (var i = 0; i < records.length; i++) {
          var r = records[i];
          if (r.target && r.target.getAttribute && r.target.getAttribute('data-bb-no')) continue;
          if (r.addedNodes && r.addedNodes.length) { schedule(650); return; }
        }
      }).observe(document.body, { childList: true, subtree: true });
    } catch (e) { }
  }

  function onSpaNavigate() {
    if (location.href === lastHref) return;
    lastHref = location.href;
    if (translated) schedule(900);
  }
  window.addEventListener('popstate', onSpaNavigate);
  window.addEventListener('hashchange', onSpaNavigate);

  function offer() {
    showPill('🌐 ' + TNAME + 'য় অনুবাদ করবেন?', 'অনুবাদ করুন', translateAll, true);
    pillTimer = setTimeout(function () { hidePill(0); }, 15000);
  }

  window.__bbTranslateNow = function () {
    if (translating) return;
    translateAll();
  };
  window.__bbOriginal = function () { return untranslate(); };
  window.__bbTranslated = function () { return translated; };

  function boot() {
    if (window.__bbBooted) return;
    window.__bbBooted = 1;
    var d = detect();
    if (d.alreadyTarget || !d.hasTranslatableText) return;
    if (AUTO) {
      // ইংরেজিসহ বাংলা ছাড়া অন্য যেকোনো ভাষার পেজ স্বয়ংক্রিয়ভাবে অনুবাদ হবে
      translateAll();
    } else {
      offer();
    }
  }

  if (document.body) boot();
  else document.addEventListener('DOMContentLoaded', boot, false);
})();
