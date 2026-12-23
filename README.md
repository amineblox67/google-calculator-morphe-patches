# Google Calculator Morphe Patches

Morphe patch bundle (`.mpp`) that unlocks **Google Calculator's** built-in **unit & currency converter (Rosetta)** on any Android phone — no root required.

## Patches

| Patch | Description | Default |
| :--- | :--- | :---: |
| **Unlock unit converter** | Enables the Rosetta unit & currency converter Phenotype flag (`45810769`), bypasses the `com.google.android.feature.PIXEL_EXPERIENCE` device check, and enables the non-Pixel converter fallback flag (`45814182`) when present. | ✅ |
| **Unlock Ask Math & custom tools** | Enables the Abacus (Ask Math / Pixel Solver) flags (`45814179`, `45816540`, `45818422`) and bypasses the Pixel device check to reveal the Ask Math button and custom tools (`My tools`) UI. | ✅ |
| **Bypass GMS SecurityException** | Prevents crashes from GMSCore/DroidGuard `SecurityException` checks when running a re-signed non-root APK. | ✅ |

> **Note:** Unlocking **Ask Math & custom tools** enables the full client-side UI (button, splash screen, bottom sheet, and `My tools`), but Google's remote Gemini backend (`pixelmerlin-pa.googleapis.com`) enforces server-side attestation / Pixel 11 exclusivity for live AI queries.

All fingerprints match on string constants and bytecode signatures rather than obfuscated class names, so the bundle is resilient across Google Calculator 10.x builds.

## Supported App

- **App:** Google Calculator (`com.google.android.calculator`)
- **Confirmed version:** `10.0` (APKM / split APK bundle)
- **Experimental:** Any other version matching the fingerprints

## How to Use

### Option 1: Morphe Manager (Android, no root)

1. Build (or grab) `patches/build/libs/patches-1.0.0.mpp` and copy it to your phone (e.g. `/sdcard/Download/`).
2. Open **Morphe Manager** → **Sources** → add the local `.mpp` bundle.
3. Select **Google Calculator** (`com.google.android.calculator` v10.0+ APKM/APK).
4. Ensure **Unlock unit converter** (and **Bypass GMS SecurityException**) are enabled.
5. Tap **Patch** and install the patched app.

### Option 2: Morphe Desktop (CLI)

```bash
morphe-desktop patch \
  --patches patches/build/libs/patches-1.0.0.mpp \
  calculator-10.0.apkm
```

## Building Locally

Requires **JDK 17+**. To build the patch bundle and verify Android API compatibility:

```bash
./gradlew :patches:build :patches:checkAndroidApi :patches:generatePatchesList
```

To build the Android-ready `.mpp` archive (requires Android SDK for the extension step if enabled):

```bash
./gradlew buildAndroid
```

The generated bundle is placed in `patches/build/libs/patches-1.0.0.mpp`.

## Project Layout

```text
patches/src/main/kotlin/app/calculator/morphe/patches/
├── shared/
│   └── Constants.kt                       # Compatibility metadata for com.google.android.calculator
└── calculator/
    ├── Fingerprints.kt                    # String/bytecode fingerprints for gating & flags
    ├── UnlockUnitConverterPatch.kt        # Main unit & currency converter unlock patch
    └── BypassGmsSecurityExceptionPatch.kt # Safe GMS SecurityException handler patch
```

## License

Licensed under the [GNU General Public License v3.0](LICENSE).
