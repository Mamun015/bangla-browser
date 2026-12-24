/*
 * Copyright © 2026 Bangla Browser (Mamun015)
 *
 * This Source Code Form is subject to the terms of the Mozilla Public
 * License, v. 2.0. If a copy of the MPL was not distributed with this
 * file, You can obtain one at https://mozilla.org/MPL/2.0/.
 *
 * The MPL-2.0 also grants the rights of the GNU GPL, LGPL and AGPL
 * licences under its Secondary Licences terms. Distributed as is,
 * without warranty of any kind. Bangla Browser is maintained by
 * Mamun015 under the MPL-2.0 license. Bangla Browser.
 */

package com.mamun015.banglabrowser

import android.app.Application
import com.mamun015.banglabrowser.core.AdBlock
import com.mamun015.banglabrowser.core.Lang
import com.mamun015.banglabrowser.core.PrefsStore
import com.mamun015.banglabrowser.core.Trace
import com.mamun015.banglabrowser.security.Backup

class BanglaBrowserApp : Application() {
    override fun onCreate() {
        super.onCreate()
        Backup.applyPendingWebViewRestore(this)
        Trace.init(this)
        Lang.init(this, PrefsStore.prefs(this))
        Thread { AdBlock.init(this) }.start()
    }
}
