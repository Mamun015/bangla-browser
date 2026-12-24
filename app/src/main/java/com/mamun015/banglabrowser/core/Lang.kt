/*
 * Copyright © 2026 Bangla Browser (Mamun015)
 *
 * This Source Code Form is subject to the terms of the Mozilla Public
 * License, v. 2.0. If a copy of the MPL was not distributed with this
 * file, You can obtain one at https://mozilla.org/MPL/2.0/.
 */

package com.mamun015.banglabrowser.core

import android.content.Context
import android.content.SharedPreferences
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow

data class AppLanguage(
    val code: String,
    val nativeName: String,
    val englishName: String,
    val translateCode: String = code,
    val isRtl: Boolean = false
)

object Lang {
    private val BENGALI = AppLanguage("bn", "বাংলা", "Bengali (Default)", translateCode = "bn", isRtl = false)
    private val ENGLISH = AppLanguage("en", "English", "ইংরেজি", translateCode = "bn", isRtl = false)

    val supportedLanguages: List<AppLanguage> = listOf(BENGALI, ENGLISH)

    private val _isEnFlow = MutableStateFlow(false)
    val isEnFlow: StateFlow<Boolean> = _isEnFlow.asStateFlow()

    private val _langFlow = MutableStateFlow("bn")
    val langFlow: StateFlow<String> = _langFlow.asStateFlow()

    private val EN: Map<String, String> = mapOf(
        // Common
        "হোম" to "Home",
        "বাতিল" to "Cancel",
        "ঠিক আছে" to "OK",
        "বন্ধ" to "Close",
        "সেভ" to "Save",
        "সেভ করুন" to "Save",
        "সংরক্ষণ করুন" to "Save",
        "ফিরিয়ে আনো" to "Reset",
        "মুছে ফেলুন" to "Delete",
        "সব মুছুন" to "Clear all",
        "সব" to "All",
        "কপি" to "Copy",
        "কপি হয়েছে" to "Copied",
        "শেয়ার" to "Share",
        "শেয়ার করুন" to "Share",
        "রিলোড" to "Reload",
        "চালু" to "On",
        "সম্পন্ন" to "Done",
        "সতর্কতা" to "Warning",
        "নিশ্চিত করুন" to "Confirm",
        "লিখুন বা সার্চ করুন" to "Search or enter URL",
        "শব্দ" to "Words",
        "পড়ার সময়" to "Read time",
        "লিংক" to "Links",
        "ছবি" to "Images",
        "স্ক্রিপ্ট" to "Scripts",
        "ভিডিও" to "Video",
        "অডিও" to "Audio",
        "ফাইল" to "Files",

        // Main Menu tiles & actions
        "এআই" to "AI",
        "রাতের মোড" to "Night mode",
        "বুকমার্ক" to "Bookmarks",
        "ইতিহাস" to "History",
        "ডাউনলোড" to "Downloads",
        "প্রাইভেট মোড" to "Incognito mode",
        "ডেস্কটপ সাইট" to "Desktop site",
        "এক্সটেনশন" to "Extensions",
        "সেটিংস" to "Settings",
        "বুকমার্ক যোগ" to "Add bookmark",
        "পেজে খুঁজুন" to "Find in page",
        "সেভ করা পেজ" to "Saved pages",
        "অনুবাদ" to "Translate",
        "সোর্স কোড" to "View source",
        "ফুল-স্ক্রিন" to "Full-screen",
        "ছবি দেখান" to "Show images",
        "মিডিয়া স্নিফার" to "Resource sniffer",
        "ইউজার-এজেন্ট" to "User-agent",
        "নেটওয়ার্ক লগ" to "Network log",
        "QR স্ক্যান" to "Scan QR code",
        "হোমে যোগ" to "Add to home screen",
        "পড়ে শোনান" to "Read aloud",
        "স্ক্রিন ঘোরানো" to "Orientation",
        "অ্যাড ব্লক" to "Ad blocking",
        "বিজ্ঞাপন চিহ্নিত" to "Mark as ad",
        "লেখার আকার" to "Text size",
        "ডেটা মুছুন" to "Clear data",
        "ডিফল্ট ব্রাউজার" to "Default browser",
        "মেনু সাজান" to "Customize menu",
        "ব্রাউজার বন্ধ করুন" to "Exit browser",
        "ব্রাউজার টুলস" to "Browser tools",
        "উপরে নিন" to "Move up",
        "নিচে নিন" to "Move down",

        // Tools Hub sections & entries
        "পড়ুন ও মিডিয়া" to "Reading & media",
        "লিংক ও শেয়ারিং" to "Links & sharing",
        "ট্যাব ও সাইট ইউটিলিটি" to "Tab & site utilities",
        "অটো স্ক্রল" to "Auto scroll",
        "হাত না লাগিয়েই পেজ ধীরে ধীরে স্ক্রল করে" to "Smoothly scroll pages hands-free",
        "আই-কেয়ার ফিল্টার" to "Eye-care filter",
        "চোখের আরামের জন্য নরম ওয়ার্ম স্ক্রিন টিণ্ট" to "Soft warm screen tint for comfortable reading",
        "রিডার মোড" to "Reader mode",
        "বিজ্ঞাপনমুক্ত পরিষ্কার আর্টিকেল ভিউ" to "Clean distraction-free article view",
        "প্লেয়ারে চালান" to "Play in player",
        "পেজের ভিডিও বিল্ট-ইন প্লেয়ারে দেখুন" to "Watch page media in built-in player",
        "ওয়েবপেজ স্ক্রিনশট" to "Page screenshot",
        "বর্তমান পেজের পরিষ্কার ছবি তুলে সেভ বা শেয়ার করুন" to "Capture, save, or share a screenshot of this page",
        "প্রিন্ট" to "Print",
        "ওয়েবপেজ প্রিন্ট করুন বা PDF হিসেবে সেভ করুন" to "Print webpage or export as PDF",
        "পেজের সব লিংক" to "Extract all links",
        "এই পেজের সব লিংক এক জায়গায় দেখুন ও কপি করুন" to "View and copy every link on this page",
        "ক্লিন লিংক কপি" to "Copy clean URL",
        "ট্র্যাকিং প্যারামিটার বাদ দিয়ে লিংক কপি করে" to "Copy URL with tracking parameters stripped",
        "পেজের QR কোড" to "Page QR code",
        "অন্য ফোনে স্ক্যান করে খুলুন" to "Scan to open on another device",
        "পেজ ইনস্পেক্টর" to "Page inspector",
        "শব্দ সংখ্যা, লিংক, ছবি ও পড়ার সময় দেখুন" to "View word count, links, images, and read time",
        "টেক্সট কপি আনলক" to "Unlock text copy",
        "কপি ব্লক করা সাইটে সিলেক্ট ও কপি চালু করে" to "Enable text selection on copy-blocked sites",
        "একদম উপরে যান" to "Scroll to top",
        "পেজের একদম উপরে দ্রুত যান" to "Smooth scroll to top of page",
        "একদম নিচে যান" to "Scroll to bottom",
        "পেজের একদম নিচে দ্রুত যান" to "Smooth scroll to bottom of page",
        "বন্ধ ট্যাব ফিরিয়ে আনুন" to "Reopen closed tab",
        "সাম্প্রতিক বন্ধ করা ট্যাব আবার খুলুন" to "Restore your recently closed tab",
        "সংরক্ষিত লগইন বসান" to "Autofill login",
        "এই সাইটের সেভ করা ইউজারনেম/পাসওয়ার্ড খোঁজে" to "Find saved username/password for this site",
        "এই সাইটের কুকি মুছুন" to "Clear site cookies",
        "শুধু বর্তমান সাইটের কুকি মুছে ফেলুন" to "Clear cookies for current site only",

        // User-agent & Orientation dialogs
        "অ্যান্ড্রয়েড মোবাইল (ডিফল্ট)" to "Android Mobile (Default)",
        "ডেস্কটপ ক্রোম (লিনাক্স)" to "Desktop Chrome (Linux)",
        "অ্যান্ড্রয়েড ট্যাবলেট" to "Android Tablet",
        "আইফোন সাফারি" to "iPhone Safari",
        "কাস্টম ইউজার-এজেন্ট" to "Custom User-Agent",
        "কাস্টম ইউজার-এজেন্ট লিখুন" to "Custom User-Agent string",
        "অটো-রোটেট" to "Auto-rotate",
        "পোর্ট্রেট (লম্বা)" to "Portrait",
        "ল্যান্ডস্কেপ (আড়াআড়ি)" to "Landscape",

        // Empty states
        "এখনো কোনো সেভ করা অফলাইন পেজ নেই।\nঅফলাইনে পড়তে মেনু থেকে 'সেভ' ব্যবহার করুন।" to "No saved offline pages yet.\nUse Save in the menu to save a webpage for offline reading.",
        "এই পেজে কোনো ম্যাচিং রিসোর্স পাওয়া যায়নি।" to "No matching resources detected on this page.",
        "এই ট্যাবে এখনো কোনো নেটওয়ার্ক রিকোয়েস্ট রেকর্ড হয়নি।" to "No network requests recorded on this tab yet.",

        // Settings headers & key rows
        "চেহারা" to "Appearance",
        "থিম" to "Theme",
        "হালকা" to "Light",
        "রাতের" to "Dark",
        "জোর করে কালো" to "Force dark",
        "সিস্টেম সেটিং" to "System default",
        "ওয়ালপেপারের রঙ" to "Dynamic colors",
        "ম্যাটেরিয়াল ইউ — ফোনের ওয়ালপেপার থেকে রঙ নেয়" to "Material You — adapts colors from your wallpaper",
        "অ্যাপের ভাষা" to "App language",
        "ওয়েবপেজও কালো" to "Dark web pages",
        "ওয়েবপেজও কালো হয়ে যায়" to "Apply dark mode to websites too",
        "স্ক্রল করলে বার লুকান" to "Hide bars on scroll",
        "শুধু টপ বার" to "Top bar only",
        "শুধু বটম বার" to "Bottom bar only",
        "সবসময় দেখাও" to "Always show",
        "টপ ও বটম উভয় বার" to "Both top & bottom bars",
        "বটম বারে AI বাটন" to "AI button in bottom bar",
        "হোম বাটনের বাম পাশে AI শর্টকাট দেখান" to "Show AI shortcut next to Home button",
        "সাধারণ" to "General",
        "সার্চ ইঞ্জিন" to "Search engine",
        "গুগল এআই মোড" to "Google AI Mode",
        "স্টার্টআপ পেজ" to "Startup page",
        "হোম পেজ" to "Home page",
        "অনুবাদ ভাষা" to "Translation language",
        "অটো অনুবাদ" to "Auto-translate",
        "গোপনীয়তা ও নিরাপত্তা" to "Privacy & security",
        "সংরক্ষিত পাসওয়ার্ড" to "Saved passwords",
        "ছোট (৮৫%)" to "Small (85%)",
        "স্বাভাবিক (১০০%)" to "Normal (100%)",
        "বড় (১১৫%)" to "Large (115%)",
        "আরও বড় (১৩০%)" to "Larger (130%)",
        "বাংলা ডাউনলোডার" to "Bangla Downloader",
        "প্রতিবার জিজ্ঞাসা" to "Ask every time",
        "সেটিংস ও পছন্দ" to "Settings & preferences",
        "আপডেট চেক করুন" to "Check for updates",
        "আমাদের সম্পর্কে" to "About",
        "হোম পেজ খুলুন" to "Open home page",
        "সমস্যা হলে পাঠাও" to "Report an issue"
    )

    fun init(context: Context, prefs: SharedPreferences) {
        val saved = prefs.getString("lang", "bn") ?: "bn"
        val normalized = if (saved == "en") "en" else "bn"
        if (saved != normalized) {
            prefs.edit().putString("lang", normalized).apply()
        }
        _langFlow.value = normalized
        _isEnFlow.value = normalized == "en"
    }

    fun code(): String = _langFlow.value

    fun isEn(): Boolean = _isEnFlow.value

    fun isRtl(code: String? = null): Boolean = false

    fun defaultTranslateCode(): String = "bn"

    fun currentLanguage(): AppLanguage = if (_langFlow.value == "en") ENGLISH else BENGALI

    fun find(code: String?): AppLanguage = if (code == "en") ENGLISH else BENGALI

    fun setLanguage(prefs: SharedPreferences, code: String) {
        val normalized = if (code == "en") "en" else "bn"
        prefs.edit().putString("lang", normalized).apply()
        _langFlow.value = normalized
        _isEnFlow.value = normalized == "en"
    }

    fun setEn(prefs: SharedPreferences, enabled: Boolean) {
        setLanguage(prefs, if (enabled) "en" else "bn")
    }

    fun t(bn: String): String = if (_isEnFlow.value) EN[bn] ?: bn else bn

    fun onOff(on: Boolean): String = if (_isEnFlow.value) {
        if (on) "On" else "Off"
    } else {
        if (on) "চালু" else "বন্ধ"
    }

    fun f(bn: String, vararg args: Any?): String {
        val fmt = t(bn)
        return try {
            String.format(fmt, *args)
        } catch (_: Exception) {
            fmt
        }
    }
}
