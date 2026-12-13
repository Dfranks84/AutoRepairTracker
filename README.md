# Auto Repair Tracker
Dennis Franks Jr. — SDC340 Project Implementation Part 2

Open this folder in Android Studio, sync Gradle, and run the app on the emulator. The original SDK and Gradle settings are retained. The app starts with an empty repair database; add your own test records.

## Test and screenshot checklist
1. Dashboard: verify zero counts on first launch.
2. Add Repair: enter year, make, model, mileage, DTC, findings, notes and status; save.
3. Repair List: verify the record appears; search by vehicle and status.
4. Repair Details: tap the record, verify all saved fields, edit the repair, then change and save its status.
5. Return to dashboard and verify updated counts. Close and relaunch to verify persistence.
6. Capture Design and Code views of all four activity XML layouts, all four activity Kotlin files and RepairStore.kt, plus emulator screenshots demonstrating the steps above. Include repair_row.xml if useful. Put screenshots in Dennis_Franks_Jr_Project_ImplementationPart2.docx.

Implementation uses explicit intents and repair IDs, SharedPreferences with JSON for local storage, and the existing four activities. No external dependencies added. Emulator/build verification must be performed in Android Studio.
