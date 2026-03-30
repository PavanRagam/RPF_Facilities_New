# Test Case: TC-007 — SR Agent Microphone Denied — Voice Interaction Unavailable Dialog

### Test Case: SR Agent — Microphone Permission Denied — Voice Interaction Unavailable Dialog Displayed

Field mapping:

- Id: _(leave blank – filled by TFS)_
- Work Item Type: Test Case
- Area Path: SpendAndAccounting\Spend ART\Facilities Plus Program\Mavericks
- Iteration Path: SpendAndAccounting\PI 25.Q1
- Priority: 1
- Test Type (Custom.TestType): Functional
- Tested By (Custom.TestedBy): QA Engineer
- Tags: FAC-User-Story-2761991, AI-Generated, Mobile, iOS, Voice-Permission, Negative

Test Data (single-line):
- Custom.TestData: iOS device with microphone permission denied — SR Agent flow

Test Data (multiline / payloads):

```text
Custom.TestDataMultiline:
- Device: iOS (iPhone/iPad)
- App: Maintenance Management
- Precondition: Microphone permission has been denied (either fresh install + "Don't Allow" or disabled in device Settings)
- Expected Dialog:
  - Title: "Voice Interaction Unavailable"
  - Subtitle: "This feature uses the microphone, which is currently turned off. AI Voice interactions will be unavailable."
  - Buttons: Cancel, Open Settings
```

Steps (maps to Microsoft.VSTS.TCM.Steps):

| # | Action (Precondition + step) | Expected Result |
|---|------------------------------|-----------------|
| 1 | Precondition: Microphone permission is denied for the app. | N/A |
| 2 | Open the app and navigate to the SR Lister. | SR Lister is displayed. |
| 3 | Click the Lumina button at the top of the SR Lister screen. | AI Policy agreement screen is displayed. |
| 4 | Click "Agree" on the AI Policy screen. | The custom "Voice Interaction Unavailable" dialog is displayed with: Title: "Voice Interaction Unavailable", Subtitle: "This feature uses the microphone, which is currently turned off. AI Voice interactions will be unavailable.", Buttons: "Cancel" and "Open Settings". |
| 5 | Verify the user has NOT entered the SR Agent experience. | User is blocked from the SR Agent interaction; the dialog is the only screen shown. |

Notes:
- The dialog content should be identical to the Inspection AI Agent dialog (same title and subtitle).
- The user must not be able to access the SR Agent without microphone permission.
