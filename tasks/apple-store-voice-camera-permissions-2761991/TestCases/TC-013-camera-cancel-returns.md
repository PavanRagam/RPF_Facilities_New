# Test Case: TC-013 — Camera Unavailable Dialog — Cancel Returns to Previous Screen

### Test Case: Camera — Cancel on Camera Unavailable Returns to Previous Screen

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
- Custom.TestData: iOS device with camera permission denied — Cancel behavior from multiple screens

Test Data (multiline / payloads):

```text
Custom.TestDataMultiline:
- Device: iOS (iPhone/iPad)
- App: Maintenance Management
- Precondition: Camera permission has been denied
- Entry points to test Cancel behavior:
  1. SR Detail > Camera button > Cancel → returns to SR Detail
  2. SR Detail > Context menu > Take a Photo > Cancel → returns to SR Detail
  3. Inspection > Area > Task > Take a photo > Cancel → returns to Inspection Task screen
```

Steps (maps to Microsoft.VSTS.TCM.Steps):

| # | Action (Precondition + step) | Expected Result |
|---|------------------------------|-----------------|
| 1 | Precondition: Camera permission is denied for the app. | N/A |
| 2 | **Path 1:** Navigate to SR Detail > Click the Camera button. | "Camera Unavailable" dialog is displayed. |
| 3 | Click "Cancel" on the dialog. | User is returned to the SR Detail screen. The user can continue using the SR Detail feature without camera access. |
| 4 | **Path 2:** Navigate to SR Detail > Open Context menu > Click "Take a Photo". | "Camera Unavailable" dialog is displayed. |
| 5 | Click "Cancel" on the dialog. | User is returned to the SR Detail screen. |
| 6 | **Path 3:** Navigate to Inspection > Click an Area > Click a Task > Click "Take a photo". | "Camera Unavailable" dialog is displayed. |
| 7 | Click "Cancel" on the dialog. | User is returned to the Inspection Task screen. |

Notes:
- Cancel must return the user to the exact screen from which they attempted to use the camera.
- The user should be able to continue using the feature without camera functionality.
