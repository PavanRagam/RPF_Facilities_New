# Test Case: TC-003 — Inspection AI Agent First-Time Microphone Prompt — User Denies

### Test Case: Inspection AI Agent — First-Time Microphone Permission Denied — Voice Interaction Unavailable Dialog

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
- Custom.TestData: Fresh install of iOS app — user denies microphone permission on first prompt

Test Data (multiline / payloads):

```text
Custom.TestDataMultiline:
- Device: iOS (iPhone/iPad)
- App: Maintenance Management (fresh install or uninstall/reinstall to reset permissions)
- Precondition: Microphone permission has NOT been previously requested
- Property: Any property with AI Inspection enabled
- Expected Dialog:
  - Title: "Voice Interaction Unavailable"
  - Subtitle: "This feature uses the microphone, which is currently turned off. AI Voice interactions will be unavailable."
  - Buttons: Cancel, Open Settings
```

Steps (maps to Microsoft.VSTS.TCM.Steps):

| # | Action (Precondition + step) | Expected Result |
|---|------------------------------|-----------------|
| 1 | Precondition: Perform a full uninstall/reinstall of the Maintenance Management app so all permissions are reset. Property with AI Inspection enabled is available. | App is freshly installed with no prior permission grants. |
| 2 | Open the app and navigate to the Inspection lister. | Inspection lister is displayed. |
| 3 | Click on an inspection from a property that has AI enabled. | Inspection details are displayed. |
| 4 | Click "Start Voice Inspection". | AI Policy agreement screen is displayed. |
| 5 | Click "I Agree" on the AI Policy screen. | System iOS prompt appears: "Maintenance Management would like to access your Microphone" with Allow and Don't Allow options. |
| 6 | Click "Don't Allow" on the iOS microphone permission prompt. | The custom "Voice Interaction Unavailable" dialog is displayed with: Title: "Voice Interaction Unavailable", Subtitle: "This feature uses the microphone, which is currently turned off. AI Voice interactions will be unavailable.", Buttons: "Cancel" and "Open Settings". |
| 7 | Verify the user has NOT entered the Inspection AI Agent experience. | User is blocked from the Agent interaction; the dialog is the only screen shown. |

Notes:
- The old default "blocked" screen should NOT be shown — only the new custom dialog.
- The user must not be able to access the Inspection Agent without microphone permission.
