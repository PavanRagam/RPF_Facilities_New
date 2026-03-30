# Test Case: TC-010 — SR Agent Both Entry Paths Verify Microphone Permission

### Test Case: SR Agent — Both Entry Paths Check Microphone Permission Before Access

Field mapping:

- Id: _(leave blank – filled by TFS)_
- Work Item Type: Test Case
- Area Path: SpendAndAccounting\Spend ART\Facilities Plus Program\Mavericks
- Iteration Path: SpendAndAccounting\PI 25.Q1
- Priority: 2
- Test Type (Custom.TestType): Functional
- Tested By (Custom.TestedBy): QA Engineer
- Tags: FAC-User-Story-2761991, AI-Generated, Mobile, iOS, Voice-Permission, Regression

Test Data (single-line):
- Custom.TestData: iOS device with microphone permission denied — verify both SR Agent entry paths

Test Data (multiline / payloads):

```text
Custom.TestDataMultiline:
- Device: iOS (iPhone/iPad)
- App: Maintenance Management
- Precondition: Microphone permission has been denied
- Entry Path 1: SR Lister > Lumina button (top of screen) > AI Policy
- Entry Path 2: SR Lister > Add button > Voice Assistant button (top of screen) > AI Policy
```

Steps (maps to Microsoft.VSTS.TCM.Steps):

| # | Action (Precondition + step) | Expected Result |
|---|------------------------------|-----------------|
| 1 | Precondition: Microphone permission is denied for the app. | N/A |
| 2 | **Path 1:** Navigate to SR Lister > Click the Lumina button at the top of the screen. | AI Policy agreement screen is displayed. |
| 3 | Click "Agree" on the AI Policy screen. | "Voice Interaction Unavailable" dialog is displayed (microphone permission check occurred before entering SR Agent). |
| 4 | Click "Cancel" to dismiss the dialog. | User is returned to SR Lister. |
| 5 | **Path 2:** Navigate to SR Lister > Click the Add button. | Manual Create SR wizard screen is displayed. |
| 6 | Click the Voice Assistant button at the top of the screen. | AI Policy agreement screen is displayed (or microphone check triggers if AI Policy was already agreed to). |
| 7 | Click "Agree" on the AI Policy screen (if prompted). | "Voice Interaction Unavailable" dialog is displayed (microphone permission check occurred before entering SR Agent). |
| 8 | Verify both paths consistently check microphone permission. | Both entry paths correctly block access to the SR Agent when microphone permission is denied and show the same "Voice Interaction Unavailable" dialog. |

Notes:
- This is a regression test to ensure no entry path bypasses the microphone permission check.
- Both paths must show the identical "Voice Interaction Unavailable" dialog.
