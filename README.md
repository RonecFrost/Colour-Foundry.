# Colour Foundry v0.4

Offline, ad-free adult paint-by-number prototype with imported artwork, palette filters, Zen recolouring, hints, local saves and PNG/JPEG export.

Build with JDK 17, Gradle 8.7 and Android SDK 34 using `gradle :app:assembleDebug`. GitHub Actions compiles and publishes the APK on pushes to main. Prototype; device testing pending.

V0.2 adds switchable pixel/rounded art styles, a two-confirmation five-second full-art hint, project naming, renaming and search. Existing IndexedDB schema unchanged. Debug signing key cached for future builds; V0.1 used an uncached debug key and Android may reject an in-place upgrade.

V0.3 adds locally saved palettes (IndexedDB v2, preserves the existing puzzles store), Pre-Pick palette selection, luminance-based psychedelic spectrum, opt-in dominant hue preview and an in-place five-second solved preview. Existing puzzle colours are not automatically regenerated. Existing project palette application maps colours by brightness rank without modifying region IDs or completion.

V0.4 adds spatial tie-dye Psychedelic with four adjustable controls and a repeatable seed, preserves the old brightness spectrum as Thermal, and adds the approved hummingbird launcher artwork. Existing puzzles remain unchanged; new generations assign existing regions to the selected colour palette without splitting them. Launcher uses a 96px WebP derived from the selected artwork.
