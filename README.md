# Mobile 1 — Task 2

**Student:** Sohila Adel Al-Ashqar  
**University ID:** 2320223290

Five independent Android applications in a single Android Studio Gradle project. All modules use Java, XML layouts and Material components. Each module has a unique app ID and can be installed and run separately.

| Application | Module | Features |
| --- | --- | --- |
| Dice Roller | diceroller | Random dice values (1–6), updates the image |
| Lemonade | lemonade | Four interactive stages, random squeeze count (2–4), restart |
| Tip Calculator | tipcalculator | Bill and tip percentage, automatic calculation, round-up switch |
| Affirmations | affirmations | Scrollable vertical list of six picture cards |
| Courses List | courseslist | Scrollable grid with two columns, course images, names & lesson count |

## Open and run

1. Extract the ZIP file.
2. Android Studio → Open → choose the **MOB1-Task2-SuhylaAlashqar** directory (the folder containing settings.gradle).
3. Let Gradle sync and install Android SDK Platform 35 when prompted. The first sync requires internet access. A compatible JDK 17 or later is needed (use Android Studio's embedded JDK).
4. Select an emulator or a connected Android phone (Android 7.0 / API 24 or later).
5. Select the desired module from the run configuration menu: diceroller, lemonade, tipcalculator, affirmations, or courseslist. If a module is not listed, create an Android App run configuration and set its module to that module.
6. Click Run. Each module is a separate application.

## Light and Dark Mode

The applications follow the device display theme using day and night resource folders. Switch the device theme under Settings → Display → Dark theme, then open each app and capture a screenshot in both modes.

## Submission

- Create the GitHub repository named **MOB1-Task2-SuhylaAlashqar**.
- Upload the entire extracted project folder, including the Gradle wrapper and all five module folders. Do not upload local.properties, .gradle, .idea, or build output folders.
- Run all five applications and take screenshots in both light and dark mode.
- Upload the screenshots to a Google Drive folder and submit the required links on Moodle.

## Test checklist

- Dice Roller: press Roll repeatedly; the image always represents 1–6.
- Lemonade: pick a lemon, squeeze it 2–4 times, drink the lemonade, then tap the empty glass to restart.
- Tip Calculator: enter 650 and 12%; expected tip: $78.00. Enter 45.25 and 15%; expected amount $6.79 (unrounded) or $7.00 (round-up enabled).
- Affirmations: scroll through all six cards.
- Courses List: verify 14 cards in two columns; scroll to the last row.
- Verify that each app is readable in both device themes.

The dice and lemonade vector drawables were supplied in the course Drive folder and retain their original license headers. Other images are bundled inside the project.
