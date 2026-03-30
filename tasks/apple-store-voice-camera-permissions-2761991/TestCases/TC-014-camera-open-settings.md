# Test Case: TC-014 — Camera Unavailable Dialog — Open Settings

### Test Case: Camera — Open Settings Navigates to Camera Permission Settings

Field mapping:

- Id: _(leave blank – filled by TFS)_
- Work Item Type: Test Case
- Area Path: SpendAndAccounting\Spend ART\Facilities Plus Program\Mavericks
- Iteration Path: SpendAndAccounting\PI 25.Q1
- Priority: 1
- Test Type (Custom.TestType): Functional
- Tested By (Custom.TestedBy): QA Engineer
- Tags: FAC-User-Story-2761991, AI-Generated, Mobile, iOS, Camera-Permission, Positive

Test Data (single-line):
- Custom.TestData: iOS device with camera permission denied — Open Settings from Camera Unavailable dialog

Test Data (multiline / payloads):

```text
Custom.TestDataMultiline:
- Device: iOS (iPhone/iPad)
- App: Maintenance Management
- Precondition: Camera permission has been denied
- iOS Behavior: On iOS, once "Don't Allow" is tapped, the system prompt cannot be reshown.
  "Open Settings" should navigate to the device's app settings page for camera toggle.
```

Steps (maps to Microsoft.VSTS.TCM.Steps):

| # | Action (Precondition + step) | Expected Result |
|---|------------------------------|-----------------|
| 1 | Precondition: Camera permission is denied for the app. | N/A |
| 2 | Navigate to SR Detail > Click the Camera button. | "Camera Unavailable" dialog is displayed with Cancel and Open Settings buttons. |
| 3 | Click "Open Settings" on the dialog. | On first denial (system prompt available): The system "Maintenance Management would like to access your Camera" prompt is re-displayed. On subsequent attempts (iOS restriction): The device Settings app opens to the Maintenance Management app settings page where the user can toggle Camera access. |
| 4 | Grant camera permission (via system prompt or device settings toggle). | Camera permission is now enabled for the app. |
| 5 | Navigate back to the Maintenance Management app and click the Camera button on SR Detail again. | Camera launches directly without any "Camera Unavailable" dialog. Photo can be taken successfully. |

Notes:
- After granting camera permission through settings, the camera should work from all entry points in the app.
- The "Camera Unavailable" dialog should no longer appear for any camera action.
