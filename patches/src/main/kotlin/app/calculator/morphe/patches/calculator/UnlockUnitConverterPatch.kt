package app.calculator.morphe.patches.calculator

import app.morphe.patcher.extensions.InstructionExtensions.addInstructions
import app.morphe.patcher.patch.patch
import app.morphe.patcher.util.proxy.mutableTypes.MutableMethod
import app.calculator.morphe.patches.shared.Constants.COMPATIBILITY_GOOGLE_CALCULATOR

internal fun MutableMethod.returnEarlyBoolean(value: Boolean) {
    val constVal = if (value) "0x1" else "0x0"
    addInstructions(
        0,
        """
            const/4 v0, $constVal
            return v0
        """
    )
}

@Suppress("unused")
val unlockUnitConverterPatch = patch(
    name = "Unlock unit converter",
    description = "Unlocks Google Calculator's built-in unit & currency converter (Rosetta) on any Android phone by bypassing the Pixel device check and enabling its feature flags.",
    default = true
) {
    compatibleWith(COMPATIBILITY_GOOGLE_CALCULATOR)

    execute {
        // 1. Enable the Rosetta unit & currency converter Phenotype flag (45810769).
        RosettaUnitConverterFlagFingerprint.method.returnEarlyBoolean(true)

        // 2. Bypass the PIXEL_EXPERIENCE system feature check so non-Pixel phones pass gating.
        PixelExperienceCheckFingerprint.methodOrNull?.returnEarlyBoolean(true)

        // 3. Enable the non-Pixel converter fallback Phenotype flag (45814182) if present in this build.
        NonPixelConverterFallbackFlagFingerprint.methodOrNull?.returnEarlyBoolean(true)
    }
}
