# Test Case: TC-009 — SR Agent Voice Interaction Unavailable — Open Settings

### Test Case: SR Agent — Open Settings Navigates to Microphone Permission Settings

Field mapping:

- Id: _(leave blank – filled by TFS)_
- Work Item Type: Test Case
- Area Path: SpendAndAccounting\Spend ART\Facilities Plus Program\Mavericks
- Iteration Path: SpendAndAccounting\PI 25.Q1
- Priority: 1
- Test Type (Custom.TestType): Functional
- Tested By (Custom.TestedBy): QA Engineer
- Tags: FAC-User-Story-2761991, AI-Generated, Mobile, iOS, Voice-Permission, Positive

Test Data (single-line):
- Custom.TestData: iOS device with microphone permission denied — Open Settings from SR Agent flow

Test Data (multiline / payloads):

```text
Custom.TestDataMultiline:
- Device: iOS (iPhone/iPad)
- App: Maintenance Management
- Precondition: Microphone permission has been denied
- iOS Behavior: On iOS, once "Don't Allow" is tapped, the system prompt cannot be reshown.
  "Open Settings" should navigate to the device's app settings page.
```

Steps (maps to Microsoft.VSTS.TCM.Steps):

| # | Action (Precondition + step) | Expected Result |
|---|------------------------------|-----------------|
| 1 | Precondition: Microphone permission is denied for the app. | N/A |
| 2 | Navigate to SR Lister > Click the Lumina button > Click "Agree" on AI Policy. | "Voice Interaction Unavailable" dialog is displayed. |
| 3 | Click "Open Settings" on the dialog. | On first denial (system prompt available): The system "Maintenance Management would like to access your Microphone" prompt is re-displayed. On subsequent attempts: The device Settings app opens to the Maintenance Management app settings page where the user can toggle Microphone access. |
| 4 | Grant microphone permission (via system prompt or device settings toggle). | Microphone permission is now enabled for the app. |
| 5 | Navigate back to the Maintenance Management app and attempt to access the SR Agent via Lumina button again. | User enters the SR Agent experience successfully without seeing the "Voice Interaction Unavailable" dialog. |

Notes:
- Behavior should be identical to the Inspection AI Agent Open Settings flow.
- After granting permission, all voice-related features (both Inspection and SR Agent) should work.
