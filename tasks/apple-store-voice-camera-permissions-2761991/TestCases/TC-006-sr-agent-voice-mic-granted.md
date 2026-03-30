# Test Case: TC-006 — SR Agent Access with Microphone Already Granted

### Test Case: SR Agent — Microphone Permission Previously Granted via SR Lister Lumina Button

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
- Custom.TestData: iOS device with microphone permission already granted for MM app

Test Data (multiline / payloads):

```text
Custom.TestDataMultiline:
- Device: iOS (iPhone/iPad)
- App: Maintenance Management
- Precondition: Microphone permission previously granted in device Settings
```

Steps (maps to Microsoft.VSTS.TCM.Steps):

| # | Action (Precondition + step) | Expected Result |
|---|------------------------------|-----------------|
| 1 | Precondition: iOS device with Maintenance Management app installed. Microphone permission has been previously granted for the app. | N/A |
| 2 | Open the app and navigate to the SR Lister. | SR Lister is displayed. |
| 3 | Click the Lumina button at the top of the SR Lister screen. | AI Policy agreement screen is displayed. |
| 4 | Click "Agree" on the AI Policy screen. | No microphone permission prompt is shown. User enters the SR Agent experience directly. |
| 5 | Verify the SR Agent experience loads and microphone is functional. | SR Agent voice interaction works correctly with microphone active. |

Notes:
- This test verifies the happy path for SR Agent access when microphone is already granted.
- The user should NOT see a "Voice Interaction Unavailable" dialog.
