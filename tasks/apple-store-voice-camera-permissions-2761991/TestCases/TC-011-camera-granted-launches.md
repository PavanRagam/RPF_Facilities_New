# Test Case: TC-011 — Camera Permission Granted — Camera Launches Successfully

### Test Case: Camera — Permission Previously Granted — Camera Launches from SR Detail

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
- Custom.TestData: iOS device with camera permission already granted for MM app

Test Data (multiline / payloads):

```text
Custom.TestDataMultiline:
- Device: iOS (iPhone/iPad)
- App: Maintenance Management
- Precondition: Camera permission previously granted in device Settings
- Entry point: SR Detail > Camera button
```

Steps (maps to Microsoft.VSTS.TCM.Steps):

| # | Action (Precondition + step) | Expected Result |
|---|------------------------------|-----------------|
| 1 | Precondition: iOS device with Maintenance Management app installed. Camera permission has been previously granted for the app. | N/A |
| 2 | Open the app and navigate to an existing Service Request. | SR Detail screen is displayed. |
| 3 | Click the Camera button on the SR Detail screen. | Camera launches directly without any permission prompt or dialog. |
| 4 | Take a photo using the camera. | Photo is captured successfully and attached to the Service Request. |

Notes:
- This test verifies the happy path where camera permission is already granted.
- No "Camera Unavailable" dialog should appear.
