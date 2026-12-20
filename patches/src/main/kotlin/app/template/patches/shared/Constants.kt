package app.ghostunpacker.patches.shared

import app.morphe.patcher.patch.ApkFileType
import app.morphe.patcher.patch.AppTarget
import app.morphe.patcher.patch.Compatibility

object Constants {
    /**
     * Compatibility declaration for Spotify.
     *
     * Package name and main activity were extracted from the fingerprint
     * in `app.ghostunpacker.patches.spotify.Fingerprints.kt`.
     */
    val COMPATIBILITY_SPOTIFY = Compatibility(
        name = "Spotify",
        packageName = "com.spotify.music",
        apkFileType = ApkFileType.APK,
        // Spotify brand green.
        appIconColor = 0xFF1DB954,
        targets = listOf(
            // Versión confirmada como 100% funcional con los parches.
            AppTarget(
                version = "9.2.10.3040"
            ),
            // Cualquier versión más nueva: experimental.
            AppTarget(
                version = null,
                isExperimental = true
            )
        )
    )
}
