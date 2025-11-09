# II3510_2526_Skills_G1_Fonts - Custom Fonts Integration

This repository is intentionally left partially unfinished. Your task is to add
real font files and wire them into the app's typography so the UI uses your
chosen fonts.

What has been prepared for you

- `app/src/main/java/com/example/ii3510_2526_skills_g1_fonts/ui/theme/Type.kt` — exposes
  `AppTypography` (currently using `FontFamily.Default`) so you can replace it
  with your own `FontFamily`.
- `app/src/main/java/com/example/ii3510_2526_skills_g1_fonts/ui/theme/Theme.kt` — already
  uses `AppTypography` so once your fonts are wired, they will apply app-wide.
- The app displays a single-page typography showcase (`MainActivity.kt`) with
  many headings and paragraphs so font changes are obvious.

Checklist — finish these steps

1. Add font files

   - Put TTF or OTF files in `app/src/main/res/font/`.
   - Filenames must be lowercase and use only characters [a-z0-9_.].
   - Suggested starter names (optional): `custom_regular.ttf`, `custom_bold.ttf`.

2. Wire fonts into the app (recommended for Compose)

   - Create a Kotlin `FontFamily` and reference your fonts, for example:

     ```kotlin
     val customFont = FontFamily(
         Font(R.font.custom_regular, FontWeight.Normal),
         Font(R.font.custom_bold, FontWeight.Bold)
     )
     ```

   - Open `app/src/main/java/com/example/ii3510_2526_skills_g1_fonts/ui/theme/Type.kt`
     and replace `FontFamily.Default` in `AppTypography` with your `customFont` for
     the styles you wish to change.

   - Alternatively, you may create an XML `font-family` resource under `res/font`
     and reference it via `R.font`.

3. Build and run

   - From the project root (PowerShell):

     ```powershell
     .\gradlew assembleDebug
     .\gradlew installDebug   # installs on connected device/emulator
     ```

Troubleshooting

- If the build fails after adding fonts, ensure filenames are valid and resources
  are placed under `res/font/`.
- If a font doesn't show as expected, confirm you set the `fontFamily` in
  `AppTypography` and that `Theme.kt` uses `AppTypography` (already done).

Notes

- The app intentionally shows a single-page showcase so you can clearly see
  differences in weight, spacing, and line-height across display/headline/title/
  body/label styles after you change the font.
