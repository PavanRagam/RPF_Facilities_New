# Test Case: TC-004 — Voice Interaction Unavailable Dialog — Cancel Returns to Origin Screen (Inspection)

### Test Case: Inspection AI Agent — Cancel on Voice Interaction Unavailable Returns to Correct Screen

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
- Custom.TestData: iOS device with microphone permission denied — test Cancel from 3 entry points

Test Data (multiline / payloads):

```text
Custom.TestDataMultiline:
- Device: iOS (iPhone/iPad)
- App: Maintenance Management
- Precondition: Microphone permission has been denied
- Property: Any property with AI Inspection enabled
- Entry Points to test Cancel behavior:
  1. Inspection lister > Inspection > Start Voice Inspection > I Agree > Cancel → returns to Inspection Summary
  2. Inspection lister > Inspection > Start Inspection > Lumina button (Area screen) > I Agree > Cancel → returns to Inspection Area screen
  3. Inspection lister > Inspection > Start Inspection > Area > Lumina button (Task screen) > I Agree > Cancel → returns to Inspection Task screen
```

Steps (maps to Microsoft.VSTS.TCM.Steps):

| # | Action (Precondition + step) | Expected Result |
|---|------------------------------|-----------------|
| 1 | Precondition: Microphone permission is denied for the app. Property with AI Inspection enabled is available. | N/A |
| 2 | **Path 1:** Navigate to Inspection lister > Click an AI-enabled inspection > Click "Start Voice Inspection" > Click "I Agree". | "Voice Interaction Unavailable" dialog is displayed. |
| 3 | Click "Cancel" on the dialog. | User is returned to the Inspection Summary screen (the screen they were on before clicking Start Voice Inspection). |
| 4 | **Path 2:** Navigate to Inspection lister > Click an AI-enabled inspection > Click "Start Inspection" > Click the Lumina button on the Area screen > Click "I Agree" (if prompted). | "Voice Interaction Unavailable" dialog is displayed. |
| 5 | Click "Cancel" on the dialog. | User is returned to the Inspection Area screen. |
| 6 | **Path 3:** Navigate to Inspection lister > Click an AI-enabled inspection > Click "Start Inspection" > Click on an Area > Click the Lumina button on the Task screen > Click "I Agree" (if prompted). | "Voice Interaction Unavailable" dialog is displayed. |
| 7 | Click "Cancel" on the dialog. | User is returned to the Inspection Task screen. |

Notes:
- Cancel must return the user to the exact screen from which they initiated the AI Agent action.
- The user should remain within the Inspection flow, not be redirected to the SR or home screen.
