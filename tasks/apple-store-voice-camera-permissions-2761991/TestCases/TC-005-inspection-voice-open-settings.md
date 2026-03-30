# Test Case: TC-005 — Voice Interaction Unavailable Dialog — Open Settings (Inspection)

### Test Case: Inspection AI Agent — Open Settings Re-displays Microphone Permission Prompt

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
- Custom.TestData: iOS device with microphone permission denied — test Open Settings behavior

Test Data (multiline / payloads):

```text
Custom.TestDataMultiline:
- Device: iOS (iPhone/iPad)
- App: Maintenance Management
- Precondition: Microphone permission has been denied
- Property: Any property with AI Inspection enabled
- iOS Behavior Note: On iOS, once "Don't Allow" is tapped on the system permission dialog, 
  the system dialog cannot be shown again programmatically (Apple design).
  "Open Settings" should navigate to the device's app settings page where the user can 
  manually enable microphone access.
```

Steps (maps to Microsoft.VSTS.TCM.Steps):

| # | Action (Precondition + step) | Expected Result |
|---|------------------------------|-----------------|
| 1 | Precondition: Microphone permission is denied for the app. Property with AI Inspection enabled is available. | N/A |
| 2 | Navigate to Inspection lister > Click an AI-enabled inspection > Click "Start Voice Inspection" > Click "I Agree". | "Voice Interaction Unavailable" dialog is displayed with Cancel and Open Settings buttons. |
| 3 | Click "Open Settings" on the dialog. | On first denial (system prompt available): The system "Maintenance Management would like to access your Microphone" prompt is re-displayed. On subsequent attempts (iOS restriction): The device Settings app opens to the Maintenance Management app settings where the user can toggle Microphone access. |
| 4 | Grant microphone permission (either via system prompt or device settings). | Microphone permission is now enabled for the app. |
| 5 | Navigate back to the Maintenance Management app and attempt to access the Inspection AI Agent again. | User enters the Inspection AI Agent experience successfully without seeing the "Voice Interaction Unavailable" dialog. |

Notes:
- The behavior of "Open Settings" differs based on whether this is the first denial or subsequent attempts (iOS limitation).
- After granting permission through settings, the app should recognize the updated permission state.
