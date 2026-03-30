# Test Case: TC-019 — Permission Revoked Mid-Session via Device Settings

### Test Case: Edge — User Revokes Permission via Device Settings While App Is Open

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
- Custom.TestData: iOS device — permission revoked via device Settings while app is backgrounded

Test Data (multiline / payloads):

```text
Custom.TestDataMultiline:
- Device: iOS (iPhone/iPad)
- App: Maintenance Management
- Precondition: Both microphone and camera permissions are currently granted
- Scenario: User navigates to device Settings > MM app settings and revokes permissions,
  then returns to the app to verify dialogs appear correctly
```

Steps (maps to Microsoft.VSTS.TCM.Steps):

| # | Action (Precondition + step) | Expected Result |
|---|------------------------------|-----------------|
| 1 | Precondition: Microphone and camera permissions are both granted. App is open. | N/A |
| 2 | Verify microphone works: Navigate to Inspection > Start Voice Inspection. | Inspection AI Agent loads successfully. |
| 3 | Exit the Inspection Agent. Minimize the app. | App goes to background. |
| 4 | Open iOS Settings > Maintenance Management > Toggle Microphone to OFF. | Microphone permission is revoked. |
| 5 | Navigate back to the Maintenance Management app. | App resumes. |
| 6 | Navigate to Inspection > Start Voice Inspection again. | "Voice Interaction Unavailable" dialog is displayed. The app detects the revoked permission. |
| 7 | Click Cancel. Minimize the app again. | App goes to background. |
| 8 | Open iOS Settings > Maintenance Management > Toggle Camera to OFF. | Camera permission is revoked. |
| 9 | Navigate back to the app > SR Detail > Click Camera button. | "Camera Unavailable" dialog is displayed. The app detects the revoked camera permission. |

Notes:
- This is the reverse of TC-018, testing that the app correctly detects revoked permissions.
- The app should check permissions each time before attempting to use mic or camera, not cache the result.
- No crash or unexpected behavior should occur when permissions are revoked mid-session.
