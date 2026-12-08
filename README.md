# Colour Foundry v0.2

Offline, ad-free adult paint-by-number prototype with imported artwork, palette filters, Zen recolouring, hints, local saves and PNG/JPEG export.

Build with JDK 17, Gradle 8.7 and Android SDK 34 using `gradle :app:assembleDebug`. GitHub Actions compiles and publishes the APK on pushes to main. Prototype; device testing pending.

V0.2 adds switchable pixel/rounded art styles, a two-confirmation five-second full-art hint, project naming, renaming and search. Existing IndexedDB schema unchanged. Debug signing key cached for future builds; V0.1 used an uncached debug key and Android may reject an in-place upgrade.
