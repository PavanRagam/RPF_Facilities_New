# Test Case: TC-001 — Inspection AI Agent Access with Microphone Already Granted

### Test Case: Inspection AI Agent — Microphone Permission Previously Granted via Start Voice Inspection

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
- Custom.TestData: iOS device with microphone permission already granted for Maintenance Management app

Test Data (multiline / payloads):

```text
Custom.TestDataMultiline:
- Device: iOS (iPhone/iPad)
- App: Maintenance Management
- Precondition: Microphone permission previously granted in device Settings
- Property: Any property with AI Inspection enabled
```

Steps (maps to Microsoft.VSTS.TCM.Steps):

| # | Action (Precondition + step) | Expected Result |
|---|------------------------------|-----------------|
| 1 | Precondition: iOS device with Maintenance Management app installed. Microphone permission has been previously granted for the app. Property with AI Inspection enabled is available. | N/A |
| 2 | Open the app and navigate to the Inspection lister. | Inspection lister is displayed. |
| 3 | Click on an inspection from a property that has AI enabled. | Inspection details are displayed. |
| 4 | Click "Start Voice Inspection". | AI Policy agreement screen is displayed. |
| 5 | Click "I Agree" on the AI Policy screen. | No microphone permission prompt is shown. User proceeds to Assign screen (if prompted) or enters the Inspection AI Agent experience directly. |
| 6 | Complete the Assign step (if prompted). | User enters the Inspection AI Agent experience successfully with microphone active. |

Notes:
- This test verifies the happy path where microphone is already granted.
- The user should NOT see a "Voice Interaction Unavailable" dialog.
- Microphone should be functional for voice inspection interactions.
