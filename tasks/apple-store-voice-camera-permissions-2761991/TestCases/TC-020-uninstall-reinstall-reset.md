# Test Case: TC-020 — Full Uninstall/Reinstall Resets All Permissions

### Test Case: Edge — Uninstall and Reinstall Resets Mic and Camera Permissions to First-Time Prompt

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
- Custom.TestData: iOS device — full uninstall and reinstall to reset all permissions

Test Data (multiline / payloads):

```text
Custom.TestDataMultiline:
- Device: iOS (iPhone/iPad)
- App: Maintenance Management
- Precondition: App was previously installed with BOTH mic and camera denied
- Scenario: Uninstall the app completely, reinstall from TestFlight or App Store,
  verify that system permission prompts appear again on first use
```

Steps (maps to Microsoft.VSTS.TCM.Steps):

| # | Action (Precondition + step) | Expected Result |
|---|------------------------------|-----------------|
| 1 | Precondition: App is currently installed with microphone and camera permissions both denied. | N/A |
| 2 | Uninstall the Maintenance Management app from the device (long-press > Remove App > Delete App). | App is fully removed from device. |
| 3 | Reinstall the Maintenance Management app (from TestFlight or App Store). | App is freshly installed. |
| 4 | Open the app, log in, and navigate to Inspection > Start Voice Inspection. | System iOS prompt appears: "Maintenance Management would like to access the Microphone" with Allow and Don't Allow. This proves the permission was fully reset. |
| 5 | Click "Allow" on the microphone prompt. | Inspection AI Agent loads successfully with microphone access. |
| 6 | Exit the agent. Navigate to SR Detail > Click Camera button. | System iOS prompt appears: "Maintenance Management would like to access your Camera" with Allow and Don't Allow. This proves the camera permission was also reset. |
| 7 | Click "Allow" on the camera prompt. | Camera launches successfully. Photo can be captured. |

Notes:
- This validates that iOS correctly resets all permissions on a full uninstall/reinstall cycle.
- This is important for QA test environment setup — uninstall/reinstall is the primary way to reset permissions for testing first-time prompt flows.
- A force-quit of the app does NOT reset permissions; only full uninstall does.
