# Test Case: TC-017 — iOS Don't Allow — Open Settings Redirects to App Settings

### Test Case: iOS-Specific — After Don't Allow, Open Settings Navigates to App Settings Page

Field mapping:

- Id: _(leave blank – filled by TFS)_
- Work Item Type: Test Case
- Area Path: SpendAndAccounting\Spend ART\Facilities Plus Program\Mavericks
- Iteration Path: SpendAndAccounting\PI 25.Q1
- Priority: 1
- Test Type (Custom.TestType): Functional
- Tested By (Custom.TestedBy): QA Engineer
- Tags: FAC-User-Story-2761991, AI-Generated, Mobile, iOS, Voice-Permission, Camera-Permission, Edge-Case

Test Data (single-line):
- Custom.TestData: iOS device — permission permanently denied via Don't Allow — Open Settings behavior

Test Data (multiline / payloads):

```text
Custom.TestDataMultiline:
- Device: iOS (iPhone/iPad)
- App: Maintenance Management
- Precondition: User previously tapped "Don't Allow" on iOS system permission prompt
- iOS behavior: Once "Don't Allow" is tapped, the system dialog CANNOT be re-shown (Apple design).
  The only way to grant permission is through the device Settings app.
- Comments from dev team confirm this is expected Apple behavior.
- Applies to BOTH microphone and camera permissions.
```

Steps (maps to Microsoft.VSTS.TCM.Steps):

| # | Action (Precondition + step) | Expected Result |
|---|------------------------------|-----------------|
| 1 | Precondition: Fresh install the app. Trigger microphone permission prompt and tap "Don't Allow". | Microphone permission is permanently denied at the iOS level. |
| 2 | Navigate to Inspection > Start Voice Inspection. | "Voice Interaction Unavailable" dialog is displayed. |
| 3 | Click "Open Settings" on the dialog. | The iOS Settings app opens to the Maintenance Management app settings page (NOT a system permission prompt). The microphone toggle is visible and set to OFF. |
| 4 | Toggle the Microphone switch to ON in the Settings app. | Microphone permission is now granted. |
| 5 | Navigate back to the Maintenance Management app. | App resumes. |
| 6 | Navigate to Inspection > Start Voice Inspection again. | Inspection AI Agent loads successfully. No "Voice Interaction Unavailable" dialog appears. |
| 7 | Repeat for Camera: Navigate to SR Detail > Camera. | If camera was denied, "Camera Unavailable" dialog appears. |
| 8 | Click "Open Settings" on the Camera Unavailable dialog. | The iOS Settings app opens to the Maintenance Management app settings page. The Camera toggle is visible and set to OFF. |
| 9 | Toggle the Camera switch to ON. Navigate back to the app. | Camera permission is granted. Camera launches successfully on next attempt. |

Notes:
- This is a critical iOS-specific test case. Android behavior differs (Android may re-prompt).
- The key validation is that "Open Settings" navigates to the correct app settings page, not a dead-end.
- Per team comments: This is as per Apple's design — the system dialog cannot re-appear after "Don't Allow".
