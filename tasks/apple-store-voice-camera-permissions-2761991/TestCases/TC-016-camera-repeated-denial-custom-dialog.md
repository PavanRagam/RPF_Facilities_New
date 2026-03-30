# Test Case: TC-016 — Camera — Repeated Denial Shows Custom Dialog (Not Old Screens)

### Test Case: Camera — Second Camera Access Attempt After Denial Shows Camera Unavailable Dialog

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
- Custom.TestData: iOS device — second camera attempt after initial denial shows new custom dialog

Test Data (multiline / payloads):

```text
Custom.TestDataMultiline:
- Device: iOS (iPhone/iPad)
- App: Maintenance Management
- Precondition: Camera permission was previously denied (system prompt already used)
- Scenario: User returns to same or different screen and attempts camera again
- Expected: The new "Camera Unavailable" dialog appears (NOT the old default screens)
- Old screens to verify are NOT shown:
  - Old left image: generic blocked camera screen
  - Old right image: alternate blocked camera state
```

Steps (maps to Microsoft.VSTS.TCM.Steps):

| # | Action (Precondition + step) | Expected Result |
|---|------------------------------|-----------------|
| 1 | Precondition: Camera permission was previously denied on the system prompt. iOS will no longer show the system permission dialog. | N/A |
| 2 | Navigate to SR Detail > Click the Camera button. | The custom "Camera Unavailable" dialog is displayed with: Title: "Camera Unavailable", Subtitle: "The camera is currently turned off. You can continue using this feature without taking photos.", Buttons: "Cancel" and "Open Settings". |
| 3 | Click "Cancel" to dismiss the dialog. | User returns to SR Detail screen. |
| 4 | Click the Camera button again on the same screen. | The same custom "Camera Unavailable" dialog is displayed again (consistently). |
| 5 | Click "Cancel" to dismiss. Navigate to a different screen (e.g., Inspection > Area > Task). | Inspection Task screen is displayed. |
| 6 | Click "Take a photo" on the Inspection Task screen. | The same custom "Camera Unavailable" dialog is displayed (consistent across all screens). |
| 7 | Verify that the old default blocked camera screens are NOT shown at any point. | The old screens (generic blocked screen or alternate blocked state) never appear. Only the new custom "Camera Unavailable" dialog is shown. |

Notes:
- This test specifically validates that the old default screens have been completely replaced.
- The WI description shows two old screens that should NEVER appear after this implementation.
- Every camera attempt when permission is denied must show the new custom dialog.
