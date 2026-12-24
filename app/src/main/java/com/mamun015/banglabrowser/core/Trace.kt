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

package com.mamun015.banglabrowser.core

import android.content.Context
import java.io.File
import java.io.FileOutputStream
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

object Trace {
    private val lock = Any()
    private const val MAX = 400L * 1024L

    @Volatile
    private var logFile: File? = null

    fun init(context: Context?) {
        if (logFile != null || context == null) return
        try {
            logFile = File(context.cacheDir, "bangla-debug.txt")
        } catch (_: Exception) {
        }
    }

    fun file(context: Context?): File? {
        init(context)
        return logFile
    }

    fun w(tag: String, msg: String) {
        synchronized(lock) {
            val file = logFile ?: return
            try {
                if (file.length() > MAX) {
                    val old = File(file.parentFile, "bangla-debug-old.txt")
                    if (old.exists()) old.delete()
                    file.renameTo(old)
                }
                val ts = SimpleDateFormat("MM-dd HH:mm:ss.SSS", Locale.US).format(Date())
                val line = "$ts [${Thread.currentThread().name}] $tag: $msg\n"
                FileOutputStream(file, true).use { it.write(line.toByteArray(Charsets.UTF_8)) }
            } catch (_: Exception) {
            }
        }
    }

    fun clear() {
        synchronized(lock) {
            try {
                logFile?.delete()
            } catch (_: Exception) {
            }
        }
    }
}
