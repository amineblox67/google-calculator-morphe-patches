package app.calculator.morphe.patches.calculator

import app.calculator.morphe.patches.shared.Constants.COMPATIBILITY_GOOGLE_CALCULATOR
import app.morphe.patcher.patch.patch

@Suppress("unused")
val unlockAskMathPatch = patch(
    name = "Unlock Ask Math & custom tools",
    description = "Unlocks the Ask Math (Pixel Solver / Abacus) button and custom tools (My tools) UI on any Android phone by bypassing the Pixel device check and enabling its feature flags. Note: live Gemini backend queries may still be rejected server-side on non-Pixel 11 devices.",
    default = true
) {
    compatibleWith(COMPATIBILITY_GOOGLE_CALCULATOR)

    execute {
        // 1. Enable the Abacus (Ask Math / Pixel Solver) master switch (45814179).
        AbacusMasterFlagFingerprint.method.returnEarlyBoolean(true)

        // 2. Enable the secondary Abacus flags (45816540, 45818422) for custom tools / My tools UI.
        AbacusSecondaryFlagFingerprint.methodOrNull?.returnEarlyBoolean(true)
        AbacusCustomToolsFlagFingerprint.methodOrNull?.returnEarlyBoolean(true)

        // 3. Ensure the PIXEL_EXPERIENCE system feature check returns true even if Unit Converter patch is disabled.
        PixelExperienceCheckFingerprint.methodOrNull?.returnEarlyBoolean(true)
    }
}
