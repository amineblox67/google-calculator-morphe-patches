package app.calculator.morphe.patches.calculator

import app.morphe.patcher.Fingerprint
import app.morphe.patcher.methodCall
import app.morphe.patcher.string

/**
 * Matches the Pixel hardware capability check calling:
 * `PackageManager.hasSystemFeature("com.google.android.feature.PIXEL_EXPERIENCE")`
 * returning `Z`.
 *
 * In Google Calculator 10.0 this is obfuscated as `gww.c()Z`.
 */
object PixelExperienceCheckFingerprint : Fingerprint(
    returnType = "Z",
    parameters = emptyList(),
    filters = listOf(
        string("com.google.android.feature.PIXEL_EXPERIENCE"),
        methodCall(
            definingClass = "Landroid/content/pm/PackageManager;",
            name = "hasSystemFeature",
            returnType = "Z"
        )
    )
)

/**
 * Matches the Phenotype flag getter for the Rosetta unit & currency converter (`45810769`).
 *
 * In Google Calculator 10.0 this is obfuscated as `jtw.p()Z`.
 */
object RosettaUnitConverterFlagFingerprint : Fingerprint(
    returnType = "Z",
    parameters = emptyList(),
    filters = listOf(
        string("45810769")
    )
)

/**
 * Matches the Phenotype flag getter for the non-Pixel unit converter fallback (`45814182`).
 *
 * In Google Calculator 10.0 this is obfuscated as `jtt.b()Z`.
 */
object NonPixelConverterFallbackFlagFingerprint : Fingerprint(
    returnType = "Z",
    parameters = emptyList(),
    filters = listOf(
        string("45814182")
    )
)

/**
 * Matches the Phenotype flag getter for the Abacus (Ask Math / Pixel Solver) master switch (`45814179`).
 *
 * In Google Calculator 10.0 this is obfuscated as `jtq.i()Z`.
 */
object AbacusMasterFlagFingerprint : Fingerprint(
    returnType = "Z",
    parameters = emptyList(),
    filters = listOf(
        string("45814179")
    )
)

/**
 * Matches the secondary Abacus (Ask Math / Pixel Solver) Phenotype flag getter (`45816540`).
 *
 * In Google Calculator 10.0 this is obfuscated as `jtq.j()Z`.
 */
object AbacusSecondaryFlagFingerprint : Fingerprint(
    returnType = "Z",
    parameters = emptyList(),
    filters = listOf(
        string("45816540")
    )
)

/**
 * Matches the tertiary Abacus (custom tools / My tools) Phenotype flag getter (`45818422`).
 *
 * In Google Calculator 10.0 this is obfuscated as `jtq.k()Z`.
 */
object AbacusCustomToolsFlagFingerprint : Fingerprint(
    returnType = "Z",
    parameters = emptyList(),
    filters = listOf(
        string("45818422")
    )
)

/**
 * Matches the GMSCore broker connection method that can throw a `SecurityException`
 * when a re-signed non-root APK fails DroidGuard signature verification.
 *
 * In Google Calculator 10.0 this is obfuscated as `fuf.r(Lfve;Ljava/util/Set;)V`.
 */
object GmsGetServiceFingerprint : Fingerprint(
    returnType = "V",
    filters = listOf(
        string("IGmsServiceBroker.getService failed")
    )
)
