# Ceiling Calculator — Android project

## Build APK using Android Studio
1. Install Android Studio on a computer.
2. Extract this ZIP.
3. Android Studio → Open → select the `CeilingCalculator` folder.
4. Allow Gradle sync and install Android SDK Platform 35 if prompted.
5. Build → Build Bundle(s) / APK(s) → Build APK(s).
6. APK output: `app/build/outputs/apk/debug/app-debug.apk`.

## Included
- Room length/width
- Board dimensions and board wastage
- Main T length and spacing
- Cross T length
- Wall Angle length
- Optional unit prices
- Estimate and share result

## Calculation assumptions
- Main T runners are parallel to the room length and spaced across the room width by the entered spacing.
- Each Main T line is estimated as `ceil(room length / Main T stock length)` pieces.
- Cross T pieces are estimated between adjacent Main T lines at intervals equal to the Cross T stock length.
- Wall Angle stock pieces are `ceil(perimeter / stock length)`.
- Board count is area-based, with wastage percentage.

These are preliminary estimates, not a cutting-layout optimizer. Hangers, screws, perimeter cuts, splice details, and site-specific support spacing are not calculated. Verify the grid layout with an installer before purchasing materials.

## Build from an Android phone using GitHub Actions (no PC)
1. Create a GitHub account and a new repository.
2. Upload all files and folders from this project ZIP to the repository (including `.github/workflows/android.yml`).
3. Open the repository's Actions tab.
4. Select "Build Ceiling Calculator APK" and tap "Run workflow".
5. When the run finishes successfully, open the run and download the `Ceiling-Calculator-APK` artifact.
6. Extract the downloaded artifact ZIP; install `app-debug.apk` on your Android phone.
