# Test Case: TC-015 — Camera Permission Check from All Six Entry Points

### Test Case: Camera — Permission Check Verified from All 6 Entry Points

Field mapping:

- Id: _(leave blank – filled by TFS)_
- Work Item Type: Test Case
- Area Path: SpendAndAccounting\Spend ART\Facilities Plus Program\Mavericks
- Iteration Path: SpendAndAccounting\PI 25.Q1
- Priority: 1
- Test Type (Custom.TestType): Functional
- Tested By (Custom.TestedBy): QA Engineer
- Tags: FAC-User-Story-2761991, AI-Generated, Mobile, iOS, Camera-Permission, Regression

Test Data (single-line):
- Custom.TestData: iOS device with camera permission denied — verify all 6 camera entry points

Test Data (multiline / payloads):

```text
Custom.TestDataMultiline:
- Device: iOS (iPhone/iPad)
- App: Maintenance Management
- Precondition: Camera permission has been denied
- All 6 entry points:
  1. SR Detail > Camera button > Camera
  2. SR Detail > Context menu > Take a Photo > Camera
  3. Inspection > Click an Area > Click a task > Take a photo
  4. Asset > Click an Asset > Scroll to bottom > Photo button > Take a photo
  5. Start an AI Inspection Agent session > Click the Camera button
  6. Start an SR Agent interaction > Click the Camera button > Camera
```

Steps (maps to Microsoft.VSTS.TCM.Steps):

| # | Action (Precondition + step) | Expected Result |
|---|------------------------------|-----------------|
| 1 | Precondition: Camera permission is denied for the app. | N/A |
| 2 | **Entry 1:** Navigate to SR Detail > Click the Camera button. | "Camera Unavailable" dialog is displayed with Title: "Camera Unavailable", Subtitle: "The camera is currently turned off. You can continue using this feature without taking photos.", and Cancel/Open Settings buttons. |
| 3 | Click Cancel. Verify return to SR Detail. | User returns to SR Detail. |
| 4 | **Entry 2:** On SR Detail > Open Context menu > Click "Take a Photo". | "Camera Unavailable" dialog is displayed (same as Entry 1). |
| 5 | Click Cancel. Verify return to SR Detail. | User returns to SR Detail. |
| 6 | **Entry 3:** Navigate to Inspection > Click an Area > Click a Task > Click "Take a photo". | "Camera Unavailable" dialog is displayed (same dialog). |
| 7 | Click Cancel. Verify return to Inspection Task screen. | User returns to Inspection Task screen. |
| 8 | **Entry 4:** Navigate to Asset > Click an Asset > Scroll to the bottom > Click the Photo button. | "Camera Unavailable" dialog is displayed (same dialog). |
| 9 | Click Cancel. Verify return to Asset Detail screen. | User returns to Asset Detail screen. |
| 10 | **Entry 5:** Start an AI Inspection Agent session (with microphone granted) > Click the Camera button. | "Camera Unavailable" dialog is displayed (same dialog). |
| 11 | Click Cancel. Verify return to AI Inspection Agent session. | User returns to the AI Inspection Agent session (agent session remains active). |
| 12 | **Entry 6:** Start an SR Agent interaction (with microphone granted) > Click the Camera button. | "Camera Unavailable" dialog is displayed (same dialog). |
| 13 | Click Cancel. Verify return to SR Agent session. | User returns to the SR Agent interaction (agent session remains active). |

Notes:
- All 6 entry points must show the same "Camera Unavailable" dialog when camera permission is denied.
- None of the old default blocked screens should appear at any entry point.
- For entries 5 and 6, microphone permission must be granted first to access the Agent session.
