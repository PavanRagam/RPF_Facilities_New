# Test Case: TC-018 — Permission Granted Mid-Session via Device Settings

### Test Case: Edge — User Grants Permission via Device Settings While App Is Open

Field mapping:

- Id: _(leave blank – filled by TFS)_
- Work Item Type: Test Case
- Area Path: SpendAndAccounting\Spend ART\Facilities Plus Program\Mavericks
- Iteration Path: SpendAndAccounting\PI 25.Q1
- Priority: 2
- Test Type (Custom.TestType): Functional
- Tested By (Custom.TestedBy): QA Engineer
- Tags: FAC-User-Story-2761991, AI-Generated, Mobile, iOS, Voice-Permission, Camera-Permission, Edge-Case

Test Data (single-line):
- Custom.TestData: iOS device — permission granted via device Settings while app is backgrounded

Test Data (multiline / payloads):

```text
Custom.TestDataMultiline:
- Device: iOS (iPhone/iPad)
- App: Maintenance Management
- Precondition: Both microphone and camera permissions are denied
- Scenario: User navigates to device Settings > MM app settings and grants permissions,
  then returns to the app to verify features work
- Known issue from comments: After granting permission in Settings, user may land on
  SR summary instead of AI SR screen (confirmed as design behavior by dev team)
```

Steps (maps to Microsoft.VSTS.TCM.Steps):

| # | Action (Precondition + step) | Expected Result |
|---|------------------------------|-----------------|
| 1 | Precondition: Microphone and camera permissions are denied. App is open on the SR Lister screen. | N/A |
| 2 | Minimize the app (press Home or swipe up). | App goes to background. |
| 3 | Open iOS Settings > Scroll to Maintenance Management app > Toggle Microphone to ON. | Microphone permission is now granted in device settings. |
| 4 | Navigate back to the Maintenance Management app. | App resumes from where it was left. |
| 5 | Navigate to SR Lister > Click Lumina button (or Add > Voice Assistant). | SR Agent loads successfully. No "Voice Interaction Unavailable" dialog appears. Microphone is functional. |
| 6 | End the SR Agent session. Minimize the app again. | App goes to background. |
| 7 | Open iOS Settings > Maintenance Management > Toggle Camera to ON. | Camera permission is now granted in device settings. |
| 8 | Navigate back to the app > SR Detail > Click Camera button. | Camera launches successfully. No "Camera Unavailable" dialog appears. |

Notes:
- Per dev team comments: after granting permission in Settings, user may land on SR summary instead of AI SR screen — this is confirmed as expected behavior.
- The key validation is that the app correctly detects the permission change when it returns from the background.
