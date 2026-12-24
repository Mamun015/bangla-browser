# Copyright © 2026 Bangla Browser (Mamun015)
#
# This Source Code Form is subject to the terms of the Mozilla Public
# License, v. 2.0. If a copy of the MPL was not distributed with this
# file, You can obtain one at https://mozilla.org/MPL/2.0/.

# --- JavaScript Interfaces for WebView (CRITICAL) ---
-keepattributes JavascriptInterface
-keepattributes *Annotation*
-keepclassmembers class * {
    @android.webkit.JavascriptInterface <methods>;
}

# Keep the specific JS Bridge inner classes in BrowserViewModel
-keepclassmembers class com.mamun015.banglabrowser.ui.browser.BrowserViewModel$* {
    @android.webkit.JavascriptInterface <methods>;
}

# --- Core App Classes and Providers ---
-keep class com.mamun015.banglabrowser.BanglaBrowserApp { *; }
-keep class com.mamun015.banglabrowser.MainActivity { *; }
-keep class com.mamun015.banglabrowser.ui.player.PlayerActivity { *; }
-keep class com.mamun015.banglabrowser.core.ApkProvider { *; }

# --- Keep model and data structures ---
-keep class com.mamun015.banglabrowser.ui.browser.TabSnapshot { *; }
-keep class com.mamun015.banglabrowser.ui.browser.ClosedTabRecord { *; }
-keep class com.mamun015.banglabrowser.ui.browser.ReaderData { *; }
-keep class com.mamun015.banglabrowser.ui.browser.SavedSite { *; }
-keep class com.mamun015.banglabrowser.ui.browser.PageRecord { *; }
-keep class com.mamun015.banglabrowser.ui.browser.SuggestItem { *; }
-keep class com.mamun015.banglabrowser.ui.browser.AutofillPrompt { *; }
-keep class com.mamun015.banglabrowser.ui.browser.LinkSheetData { *; }
-keep class com.mamun015.banglabrowser.ui.browser.DownloadPickerData { *; }
-keep class com.mamun015.banglabrowser.ui.browser.TubePickerData { *; }
-keep class com.mamun015.banglabrowser.ui.browser.PendingSslWarning { *; }
-keep class com.mamun015.banglabrowser.ui.browser.UpdatePromptData { *; }
-keep class com.mamun015.banglabrowser.ui.browser.DoneBannerData { *; }
-keep class com.mamun015.banglabrowser.core.DownloadRecord { *; }
-keep class com.mamun015.banglabrowser.media.TubeStream { *; }
-keep class com.mamun015.banglabrowser.media.MediaCandidate { *; }
-keep class com.mamun015.banglabrowser.media.DownloadApps$App { *; }
-keep class com.mamun015.banglabrowser.security.Creds$Entry { *; }

# --- Kotlin Serialization ---
-keepattributes *Annotation*,Signature,InnerClasses,EnclosingMethod
-keepclassmembers class * {
    *** Companion;
}
-keepclasseswithmembers class * {
    @kotlinx.serialization.Serializable <fields>;
}
-keepclassmembers class * {
    @kotlinx.serialization.Serializable class *;
}

# --- Media3 / ExoPlayer & Biometric ---
-dontwarn androidx.media3.**
-dontwarn androidx.biometric.**
