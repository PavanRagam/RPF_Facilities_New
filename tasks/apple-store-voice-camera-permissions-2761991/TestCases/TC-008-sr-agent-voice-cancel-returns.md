# Test Case: TC-008 — SR Agent Voice Interaction Unavailable — Cancel Returns to SR Wizard

### Test Case: SR Agent — Cancel on Voice Interaction Unavailable Returns to Manual Create SR Wizard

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
- Custom.TestData: iOS device with microphone permission denied — Cancel behavior from SR Agent flow

Test Data (multiline / payloads):

```text
Custom.TestDataMultiline:
- Device: iOS (iPhone/iPad)
- App: Maintenance Management
- Precondition: Microphone permission has been denied
- Entry paths:
  1. SR Lister > Lumina button > Agree > Cancel → returns to SR Lister
  2. SR Lister > Add button > Voice Assistant button > Agree > Cancel → returns to Manual Create SR wizard
```

Steps (maps to Microsoft.VSTS.TCM.Steps):

| # | Action (Precondition + step) | Expected Result |
|---|------------------------------|-----------------|
| 1 | Precondition: Microphone permission is denied for the app. | N/A |
| 2 | **Path 1:** Navigate to SR Lister > Click the Lumina button at the top of the screen > Click "Agree" on AI Policy. | "Voice Interaction Unavailable" dialog is displayed. |
| 3 | Click "Cancel" on the dialog. | User is returned to the SR Lister screen. |
| 4 | **Path 2:** Navigate to SR Lister > Click the Add button > Click the Voice Assistant button at the top of the screen > Click "Agree" on AI Policy (if prompted). | "Voice Interaction Unavailable" dialog is displayed. |
| 5 | Click "Cancel" on the dialog. | User is returned to the Manual Create SR wizard screen. |

Notes:
- Cancel must return the user to the exact screen from which they initiated the SR Agent action.
- For Path 1 (Lumina from SR Lister), Cancel should return to the SR Lister.
- For Path 2 (Voice Assistant from Add flow), Cancel should return to the Manual Create SR wizard.
