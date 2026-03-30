# Test Case: TC-002 — Inspection AI Agent First-Time Microphone Prompt — User Allows

### Test Case: Inspection AI Agent — First-Time Microphone Permission Prompt — User Grants Access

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
- Custom.TestData: Fresh install of iOS app — microphone permission not yet determined

Test Data (multiline / payloads):

```text
Custom.TestDataMultiline:
- Device: iOS (iPhone/iPad)
- App: Maintenance Management (fresh install or uninstall/reinstall to reset permissions)
- Precondition: Microphone permission has NOT been previously requested
- Property: Any property with AI Inspection enabled
```

Steps (maps to Microsoft.VSTS.TCM.Steps):

| # | Action (Precondition + step) | Expected Result |
|---|------------------------------|-----------------|
| 1 | Precondition: Perform a full uninstall/reinstall of the Maintenance Management app so all permissions are reset. Property with AI Inspection enabled is available. | App is freshly installed with no prior permission grants. |
| 2 | Open the app and navigate to the Inspection lister. | Inspection lister is displayed. |
| 3 | Click on an inspection from a property that has AI enabled. | Inspection details are displayed. |
| 4 | Click "Start Voice Inspection". | AI Policy agreement screen is displayed. |
| 5 | Click "I Agree" on the AI Policy screen. | System iOS prompt appears: "Maintenance Management would like to access your Microphone" with Allow and Don't Allow options. |
| 6 | Click "Allow" on the iOS microphone permission prompt. | Permission is granted. User proceeds to Assign screen (if prompted) or enters the Inspection AI Agent experience directly. |
| 7 | Verify the Inspection AI Agent experience loads and microphone is functional. | Voice inspection interaction works correctly with microphone active. |

Notes:
- This test requires a fresh install to guarantee the first-time permission prompt.
- After allowing, subsequent accesses should behave like TC-001 (no prompt shown).
