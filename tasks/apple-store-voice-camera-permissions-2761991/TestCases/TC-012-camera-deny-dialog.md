# Test Case: TC-012 — Camera Permission Denied — Camera Unavailable Dialog Displayed

### Test Case: Camera — First-Time Denial — Camera Unavailable Dialog with Correct Content

Field mapping:

- Id: _(leave blank – filled by TFS)_
- Work Item Type: Test Case
- Area Path: SpendAndAccounting\Spend ART\Facilities Plus Program\Mavericks
- Iteration Path: SpendAndAccounting\PI 25.Q1
- Priority: 1
- Test Type (Custom.TestType): Functional
- Tested By (Custom.TestedBy): QA Engineer
- Tags: FAC-User-Story-2761991, AI-Generated, Mobile, iOS, Camera-Permission, Negative

Test Data (single-line):
- Custom.TestData: Fresh install of iOS app — user denies camera permission on first prompt

Test Data (multiline / payloads):

```text
Custom.TestDataMultiline:
- Device: iOS (iPhone/iPad)
- App: Maintenance Management (fresh install or uninstall/reinstall to reset permissions)
- Precondition: Camera permission has NOT been previously requested
- Expected Dialog:
  - Title: "Camera Unavailable"
  - Subtitle: "The camera is currently turned off. You can continue using this feature without taking photos."
  - Buttons: Cancel, Open Settings
```

Steps (maps to Microsoft.VSTS.TCM.Steps):

| # | Action (Precondition + step) | Expected Result |
|---|------------------------------|-----------------|
| 1 | Precondition: Perform a full uninstall/reinstall of the Maintenance Management app so all permissions are reset. | App is freshly installed with no prior permission grants. |
| 2 | Open the app and navigate to an existing Service Request. | SR Detail screen is displayed. |
| 3 | Click the Camera button on the SR Detail screen. | System iOS prompt appears: "Maintenance Management would like to access your Camera" with Allow and Don't Allow options. |
| 4 | Click "Don't Allow" on the iOS camera permission prompt. | The custom "Camera Unavailable" dialog is displayed with: Title: "Camera Unavailable", Subtitle: "The camera is currently turned off. You can continue using this feature without taking photos.", Buttons: "Cancel" and "Open Settings". |
| 5 | Verify the camera has NOT launched. | Camera is not accessible; the dialog is shown instead of the old default blocked screens. |

Notes:
- The old default screens (both the left and right images from the WI description) should NOT appear.
- Only the new custom "Camera Unavailable" dialog should be shown.
- Unlike voice permission (which blocks Agent access entirely), camera denial allows the user to continue using the feature without photos.
