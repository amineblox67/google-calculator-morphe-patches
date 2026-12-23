package app.calculator.morphe.patches.shared

import app.morphe.patcher.patch.ApkFileType
import app.morphe.patcher.patch.AppTarget
import app.morphe.patcher.patch.Compatibility

object Constants {
    val COMPATIBILITY_GOOGLE_CALCULATOR = Compatibility(
        name = "Calculator",
        packageName = "com.google.android.calculator",
        apkFileType = ApkFileType.APKM,
        appIconColor = 0x1A73E8,
        targets = listOf(
            // Confirmed Google Calculator 10.0 release containing Rosetta unit converter.
            AppTarget(
                version = "10.0",
                description = "Google Calculator 10.0 with built-in unit & currency converter"
            ),
            // Allow patching newer/other versions experimentally via string-based fingerprints.
            AppTarget(
                version = null,
                isExperimental = true
            )
        )
    )
}
