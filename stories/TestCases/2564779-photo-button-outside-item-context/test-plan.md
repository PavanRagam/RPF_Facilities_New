# Test Plan — User Story 2564779

## Story Title
[MM AI] [3.1] User clicks the Photo button outside of Item context (Camera/Gallery behavior)

## TFS Link
https://tfs.realpage.com/tfs/Realpage/SpendAndAccounting/_workitems/edit/2564779

## Story Context
> **NOTE:** In related story [User Story 2424975: [MM AI] [2.1] Response requires a photo], if the user just gave a response on a specific item and the system prompts them to take a photo, clicking the photo button automatically launches the camera for that item type. **This story covers situations where the user clicks the Camera/Gallery button OUTSIDE of that specific item-response context.**

## Scope

Validate the Camera and Gallery behavior when a user clicks the Photo button outside of an active Item response context in the MM AI Chat screen. This includes:

1. **Camera Launch (1.3)** — Device camera launches with correct Item name shown at the bottom.
2. **Item Name Truncation** — Item name exceeding 75% of screen width is truncated with `...`.
3. **25-Photo Limit (Camera)** — Camera enforces the 25-photo maximum per Task.
4. **Camera Done flow** — After tapping Done, user is returned to Chat with Photo bottom sheet expanded and scrolled to the relevant item.
5. **Gallery Launch (1.4)** — Device local photo gallery opens for selection.
6. **Gallery Done flow** — After attaching photos and tapping Done, user is returned to Chat with Photo bottom sheet expanded and scrolled to the relevant item.
7. **25-Photo Limit (Gallery)** — Gallery enforces the 25-photo maximum per Task.
8. **Photo Count Update** — Photo bottom sheet reflects the updated photo count after Camera or Gallery action.
9. **Required Photos Toggle OFF (1.5)** — All area items displayed in alphabetical order.
10. **Required Photos Toggle ON (1.5)** — List filtered to only items with "SR Required" flag response and no attached photos (yellow status), sorted alphanumerically.

---

## Test Cases (TFS / Azure DevOps Aligned)

---

### Test Case: TC-FUNC-001 — Camera launches when Photo button clicked outside item-response context

Field mapping:

- Id: _(leave blank – set by TFS)_
- Work Item Type: Test Case
- Area Path: SpendAndAccounting\AI Team - FAC
- Iteration Path: SpendAndAccounting\PI 26.Q1\Sprint 26.02
- Priority (Microsoft.VSTS.Common.Priority): 2
- Test Type (Custom.TestType): Functional
- Tested By (Custom.TestedBy): Pavan Pavan Kumar
- Tags (System.Tags): FAC-User-Story-2564779, MM-AI, Camera, Photo, Mobile

Test Data (single-line):
- Custom.TestData: MM AI App — navigate to Chat screen, tap Photo button without active item-response prompt

Test Data (multiline / payloads):

```text
Custom.TestDataMultiline:
Preconditions:
  - User is logged into MM AI app
  - Active inspection/task exists with at least one Item
  - User is on the Chat screen
  - No active item-response photo prompt is present
Action: Tap the Photo button (Camera option)
```

Steps (maps to Microsoft.VSTS.TCM.Steps):

| # | Action | Expected Result |
|---|--------|-----------------|
| 1 | Log in to the MM AI application and navigate to an active Task/Inspection Chat screen. | Chat screen is displayed with Photo button visible. |
| 2 | Ensure there is no active item-level photo prompt (i.e., no system message asking the user to take a photo for a specific response). | No guided photo prompt is shown. |
| 3 | Tap the Photo button and select the Camera option. | The device's native Camera app launches immediately. |
| 4 | Verify the camera view is active and functional. | Camera viewfinder is displayed and ready to capture. |
| 5 | Verify a label appears at the bottom center of the screen showing the Item name the user is taking a photo for. | Item name is displayed at the bottom center of the camera screen. |

---

### Test Case: TC-FUNC-002 — Item name truncated at 75% width with ellipsis in camera view

Field mapping:

- Id: _(leave blank – set by TFS)_
- Work Item Type: Test Case
- Area Path: SpendAndAccounting\AI Team - FAC
- Iteration Path: SpendAndAccounting\PI 26.Q1\Sprint 26.02
- Priority (Microsoft.VSTS.Common.Priority): 2
- Test Type (Custom.TestType): Functional
- Tested By (Custom.TestedBy): Pavan Pavan Kumar
- Tags (System.Tags): FAC-User-Story-2564779, MM-AI, Camera, Truncation, ItemName, Mobile

Test Data (single-line):
- Custom.TestData: Item with a long name exceeding 75% of device screen width

Test Data (multiline / payloads):

```text
Custom.TestDataMultiline:
Test Item Name: "Building Entrance Lobby Hallway Flooring Inspection Area North Wing"
Expected behavior:
  - If item name < 75% screen width: full name displayed
  - If item name >= 75% screen width: text cut off with "..." appended
Device widths to test: 375px (iPhone SE), 390px (iPhone 14), 430px (iPhone 14 Pro Max)
```

Steps (maps to Microsoft.VSTS.TCM.Steps):

| # | Action | Expected Result |
|---|--------|-----------------|
| 1 | Identify or create an Item whose name exceeds 75% of the device's screen width when rendered in the camera label font. | Long-name item exists in the task/inspection. |
| 2 | From the Chat screen, tap the Photo button → Camera option. | Device camera launches. |
| 3 | Observe the item name label at the bottom center of the camera screen. | The label is displayed at the bottom center. |
| 4 | Verify the label does not exceed 75% of the screen width. | Text is cut off at the 75% boundary. |
| 5 | Verify `...` (ellipsis) is appended at the end of the truncated text. | Ellipsis is visible at the end of the label. |
| 6 | Repeat with an item name that fits within 75% of the screen width. | Full item name is displayed without truncation. |

---

### Test Case: TC-FUNC-003 — Camera enforces 25-photo maximum per Task

Field mapping:

- Id: _(leave blank – set by TFS)_
- Work Item Type: Test Case
- Area Path: SpendAndAccounting\AI Team - FAC
- Iteration Path: SpendAndAccounting\PI 26.Q1\Sprint 26.02
- Priority (Microsoft.VSTS.Common.Priority): 2
- Test Type (Custom.TestType): Functional
- Tested By (Custom.TestedBy): Pavan Pavan Kumar
- Tags (System.Tags): FAC-User-Story-2564779, MM-AI, Camera, PhotoLimit, 25Photos, Mobile

Test Data (single-line):
- Custom.TestData: Task with exactly 24 existing photos; attempt to take one more, then attempt to exceed 25

Test Data (multiline / payloads):

```text
Custom.TestDataMultiline:
Precondition states:
  State A: Task has 24 existing photos (one more allowed)
  State B: Task has 25 existing photos (none allowed)
Related story: Non Functional Story 2483583 — [MM] Increase restriction on # of photos per Task to 25 (UI only)
```

Steps (maps to Microsoft.VSTS.TCM.Steps):

| # | Action | Expected Result |
|---|--------|-----------------|
| 1 | Set up a Task/Inspection that already has 24 photos attached. | Task shows 24 photos in the Photo bottom sheet. |
| 2 | From Chat screen, tap Photo button → Camera option. | Camera launches normally. |
| 3 | Take 1 photo and tap Done. | Photo is accepted; Task now shows 25 photos. Photo bottom sheet updates to 25. |
| 4 | Attempt to open Camera again from the same Task (now at 25 photos). | System prevents the user from opening the camera or taking additional photos. |
| 5 | Verify the user sees a visual indication that the photo limit (25) has been reached. | A message or disabled state is displayed indicating the 25-photo limit is reached. |
| 6 | Verify no photo is added beyond the 25-photo cap. | Photo count remains at 25 in the Photo bottom sheet. |

---

### Test Case: TC-FUNC-004 — After Camera Done: return to Chat, expand Photo bottom sheet, scroll to item

Field mapping:

- Id: _(leave blank – set by TFS)_
- Work Item Type: Test Case
- Area Path: SpendAndAccounting\AI Team - FAC
- Iteration Path: SpendAndAccounting\PI 26.Q1\Sprint 26.02
- Priority (Microsoft.VSTS.Common.Priority): 2
- Test Type (Custom.TestType): Functional
- Tested By (Custom.TestedBy): Pavan Pavan Kumar
- Tags (System.Tags): FAC-User-Story-2564779, MM-AI, Camera, PhotoBottomSheet, Navigation, Mobile

Test Data (single-line):
- Custom.TestData: Task with multiple items; take photo for middle-of-list item via Camera

Test Data (multiline / payloads):

```text
Custom.TestDataMultiline:
Preconditions:
  - Task has at least 5 items in the Photo bottom sheet
  - Target item is not at the top of the list
Steps to reproduce:
  1. Open Chat screen
  2. Expand Photo bottom sheet — note item position
  3. Close bottom sheet
  4. Tap Photo button → Camera
  5. Take a photo for a specific item
  6. Tap Done
```

Steps (maps to Microsoft.VSTS.TCM.Steps):

| # | Action | Expected Result |
|---|--------|-----------------|
| 1 | Open Chat screen for a Task with multiple items (at least 5). | Chat screen is visible. |
| 2 | Tap Photo button → Camera, select a specific item (not at top of list). | Camera launches. |
| 3 | Take at least one photo. | Photo is captured. |
| 4 | Tap the Done button in the camera view. | Camera closes. |
| 5 | Verify the app returns to the Chat screen. | Chat screen is displayed. |
| 6 | Verify the Photo bottom sheet is expanded automatically. | Photo bottom sheet opens without any user action. |
| 7 | Verify the list in the Photo bottom sheet is scrolled so the item that was photographed appears at or near the top of the visible area. | The target item is at the top of the screen; if at the very bottom of the list it's as close to the top as scrolling allows. |
| 8 | Verify the photo count for the photographed item is updated (+1). | Badge or count for that item reflects the new total. |

---

### Test Case: TC-FUNC-005 — Gallery launches when Gallery option selected outside item-response context

Field mapping:

- Id: _(leave blank – set by TFS)_
- Work Item Type: Test Case
- Area Path: SpendAndAccounting\AI Team - FAC
- Iteration Path: SpendAndAccounting\PI 26.Q1\Sprint 26.02
- Priority (Microsoft.VSTS.Common.Priority): 2
- Test Type (Custom.TestType): Functional
- Tested By (Custom.TestedBy): Pavan Pavan Kumar
- Tags (System.Tags): FAC-User-Story-2564779, MM-AI, Gallery, Photo, Mobile

Test Data (single-line):
- Custom.TestData: MM AI App — tap Photo button outside item-response context, select Gallery

Test Data (multiline / payloads):

```text
Custom.TestDataMultiline:
Preconditions:
  - User is on Chat screen, no active photo prompt
  - Device has photos in local gallery
Action: Tap Photo button → Gallery option
```

Steps (maps to Microsoft.VSTS.TCM.Steps):

| # | Action | Expected Result |
|---|--------|-----------------|
| 1 | Navigate to the Chat screen WITHOUT an active item-response photo prompt. | Chat screen visible, no guided photo prompt shown. |
| 2 | Tap the Photo button and select the Gallery option. | The device's local photo gallery opens. |
| 3 | Verify the gallery displays the user's local photos. | Photos from the device's photo library are accessible. |
| 4 | Select one or more photos and tap Done/Attach. | Selected photos are attached to the item. |
| 5 | Verify app returns to Chat screen with Photo bottom sheet expanded. | Chat screen shown with Photo bottom sheet open. |

---

### Test Case: TC-FUNC-006 — After Gallery Done: return to Chat, expand Photo bottom sheet, scroll to item

Field mapping:

- Id: _(leave blank – set by TFS)_
- Work Item Type: Test Case
- Area Path: SpendAndAccounting\AI Team - FAC
- Iteration Path: SpendAndAccounting\PI 26.Q1\Sprint 26.02
- Priority (Microsoft.VSTS.Common.Priority): 2
- Test Type (Custom.TestType): Functional
- Tested By (Custom.TestedBy): Pavan Pavan Kumar
- Tags (System.Tags): FAC-User-Story-2564779, MM-AI, Gallery, PhotoBottomSheet, Navigation, Mobile

Test Data (single-line):
- Custom.TestData: Task with multiple items; attach gallery photo for non-top item

Test Data (multiline / payloads):

```text
Custom.TestDataMultiline:
Preconditions:
  - Task has at least 5 items
  - Device gallery has available photos
  - Target item for gallery attachment is not at the top of the Photo bottom sheet list
```

Steps (maps to Microsoft.VSTS.TCM.Steps):

| # | Action | Expected Result |
|---|--------|-----------------|
| 1 | Open Chat screen for a Task with multiple items. | Chat screen displayed. |
| 2 | Tap Photo button → Gallery. | Device gallery opens. |
| 3 | Select one or more photos for a specific item (not the first item in the list). | Photos selected. |
| 4 | Tap Done/Attach in the gallery. | Gallery closes. |
| 5 | Verify the app returns to the Chat screen. | Chat screen is displayed. |
| 6 | Verify the Photo bottom sheet is automatically expanded. | Bottom sheet opens without user interaction. |
| 7 | Verify the list scrolls so the item the gallery photos were attached to is at or near the top. | Target item appears at top (or as close as possible) in the expanded bottom sheet. |
| 8 | Verify photo count on that item is updated to reflect the newly attached photos. | Count badge/number on that item is incremented correctly. |

---

### Test Case: TC-FUNC-007 — Gallery enforces 25-photo maximum per Task

Field mapping:

- Id: _(leave blank – set by TFS)_
- Work Item Type: Test Case
- Area Path: SpendAndAccounting\AI Team - FAC
- Iteration Path: SpendAndAccounting\PI 26.Q1\Sprint 26.02
- Priority (Microsoft.VSTS.Common.Priority): 2
- Test Type (Custom.TestType): Functional
- Tested By (Custom.TestedBy): Pavan Pavan Kumar
- Tags (System.Tags): FAC-User-Story-2564779, MM-AI, Gallery, PhotoLimit, 25Photos, Mobile

Test Data (single-line):
- Custom.TestData: Task with 23 existing photos; attempt to attach 3 from gallery (total would be 26)

Test Data (multiline / payloads):

```text
Custom.TestDataMultiline:
Scenario A: Task has 23 photos — attach 2 via gallery (total = 25, allowed)
Scenario B: Task has 23 photos — attempt to attach 3 via gallery (total = 26, blocked at 25)
Scenario C: Task has 25 photos — attempt to open gallery (should be prevented)
```

Steps (maps to Microsoft.VSTS.TCM.Steps):

| # | Action | Expected Result |
|---|--------|-----------------|
| 1 | Set up a Task with 23 existing photos. | Task shows 23 photos in Photo bottom sheet. |
| 2 | Tap Photo → Gallery; select 2 photos; tap Done. | 2 photos attached; total = 25. Photo count updates to 25. |
| 3 | Tap Photo → Gallery again (Task now at 25 photos). | System prevents gallery from opening, or displays 25-photo limit message. |
| 4 | Verify that no photos beyond 25 can be attached. | Photo count remains at 25. |
| 5 | Set up a fresh Task with 23 photos; open Gallery; attempt to select 5 photos. | System limits selection to 2 (to reach 25 cap) and prevents selecting more. |
| 6 | Attach the 2 allowed photos; tap Done. | Photo count updates to 25. |

---

### Test Case: TC-FUNC-008 — Photo bottom sheet count updates after Camera and Gallery actions

Field mapping:

- Id: _(leave blank – set by TFS)_
- Work Item Type: Test Case
- Area Path: SpendAndAccounting\AI Team - FAC
- Iteration Path: SpendAndAccounting\PI 26.Q1\Sprint 26.02
- Priority (Microsoft.VSTS.Common.Priority): 2
- Test Type (Custom.TestType): Functional
- Tested By (Custom.TestedBy): Pavan Pavan Kumar
- Tags (System.Tags): FAC-User-Story-2564779, MM-AI, PhotoBottomSheet, PhotoCount, Mobile

Test Data (single-line):
- Custom.TestData: Item with 0 photos initially; take 2 via Camera, then attach 3 via Gallery

Test Data (multiline / payloads):

```text
Custom.TestDataMultiline:
Starting state: Item A has 0 photos
Step 1: Take 2 photos via Camera for Item A → expected count = 2
Step 2: Attach 3 photos via Gallery for Item A → expected count = 5
Step 3: Verify bottom sheet UI reflects each count update correctly
```

Steps (maps to Microsoft.VSTS.TCM.Steps):

| # | Action | Expected Result |
|---|--------|-----------------|
| 1 | Navigate to Chat screen for a Task where Item A has 0 photos. | Photo bottom sheet shows 0 for Item A. |
| 2 | Take 2 photos via Camera for Item A; tap Done. | App returns to Chat. Photo bottom sheet shows 2 for Item A. |
| 3 | Open Gallery for Item A; attach 3 photos; tap Done. | App returns to Chat. Photo bottom sheet shows 5 for Item A. |
| 4 | Verify the count displayed in the Photo bottom sheet matches the actual number of attached photos. | Bottom sheet count = 5 for Item A, matching backend/stored count. |
| 5 | Repeat the flow for a different Item B. | Item B count increments independently; Item A count is unaffected. |

---

### Test Case: TC-FUNC-009 — Required Photos toggle OFF: all items shown alphabetically

Field mapping:

- Id: _(leave blank – set by TFS)_
- Work Item Type: Test Case
- Area Path: SpendAndAccounting\AI Team - FAC
- Iteration Path: SpendAndAccounting\PI 26.Q1\Sprint 26.02
- Priority (Microsoft.VSTS.Common.Priority): 2
- Test Type (Custom.TestType): Functional
- Tested By (Custom.TestedBy): Pavan Pavan Kumar
- Tags (System.Tags): FAC-User-Story-2564779, MM-AI, RequiredPhotos, Toggle, Sorting, Mobile

Test Data (single-line):
- Custom.TestData: Area with 5+ items of mixed photo status and flag types; Required Photos toggle = OFF

Test Data (multiline / payloads):

```text
Custom.TestDataMultiline:
Test Items (Area "North Wing"):
  - "Air Handler" — SR Required flag, 0 photos
  - "Boiler Room" — no flag, 2 photos
  - "Common Area" — SR Required flag, 1 photo
  - "Drain Cover" — no flag, 0 photos
  - "Elevator Shaft" — SR Required flag, 0 photos
Toggle state: Required Photos = OFF
Expected order: Air Handler, Boiler Room, Common Area, Drain Cover, Elevator Shaft
```

Steps (maps to Microsoft.VSTS.TCM.Steps):

| # | Action | Expected Result |
|---|--------|-----------------|
| 1 | Open the Chat/Photo bottom sheet for an Area containing multiple items with mixed statuses (some with SR Required flag, some without; some with photos, some without). | Photo bottom sheet / item list is displayed. |
| 2 | Ensure the Required Photos toggle is set to OFF. | Toggle visually shows OFF state. |
| 3 | Observe the list of items displayed. | ALL items in the Area are displayed regardless of flag or photo count. |
| 4 | Verify the items are sorted in alphabetical order. | A→Z ordering is applied to all items. |
| 5 | Verify that items with photos, without photos, with flags, and without flags are all visible in the list. | No filtering applied; all items present. |

---

### Test Case: TC-FUNC-010 — Required Photos toggle ON: filtered to SR Required + no photos (yellow status), sorted alphanumerically

Field mapping:

- Id: _(leave blank – set by TFS)_
- Work Item Type: Test Case
- Area Path: SpendAndAccounting\AI Team - FAC
- Iteration Path: SpendAndAccounting\PI 26.Q1\Sprint 26.02
- Priority (Microsoft.VSTS.Common.Priority): 2
- Test Type (Custom.TestType): Functional
- Tested By (Custom.TestedBy): Pavan Pavan Kumar
- Tags (System.Tags): FAC-User-Story-2564779, MM-AI, RequiredPhotos, Toggle, Filter, YellowStatus, Mobile

Test Data (single-line):
- Custom.TestData: Area with 5+ items — mix of SR Required flagged/unflagged, with/without photos; Required Photos toggle = ON

Test Data (multiline / payloads):

```text
Custom.TestDataMultiline:
Test Items (Area "North Wing"):
  - "Air Handler"   — SR Required flag, 0 photos  → YELLOW → INCLUDE ✓
  - "Boiler Room"   — no SR Required flag, 0 photos → EXCLUDE ✗
  - "Common Area"   — SR Required flag, 1 photo    → EXCLUDE ✗ (has photo)
  - "Drain Cover"   — no SR Required flag, 2 photos → EXCLUDE ✗
  - "Elevator Shaft"— SR Required flag, 0 photos   → YELLOW → INCLUDE ✓
Toggle state: Required Photos = ON
Expected visible items: Air Handler, Elevator Shaft (alphabetical)
```

Steps (maps to Microsoft.VSTS.TCM.Steps):

| # | Action | Expected Result |
|---|--------|-----------------|
| 1 | Open the Chat/Photo bottom sheet for an Area with items in mixed states (see test data). | Full item list visible with toggle in OFF state. |
| 2 | Turn the Required Photos toggle ON. | Toggle switches to ON state and list updates. |
| 3 | Verify that items WITHOUT the "SR Required" flag response are hidden from the list (regardless of photo count). | "Boiler Room" and "Drain Cover" are NOT displayed. |
| 4 | Verify that items WITH the "SR Required" flag that ALSO have at least 1 photo attached are hidden from the list. | "Common Area" (SR Required + 1 photo) is NOT displayed. |
| 5 | Verify that only items with "SR Required" flag AND 0 photos (yellow status) are shown. | Only "Air Handler" and "Elevator Shaft" are displayed. |
| 6 | Verify the filtered list is sorted alphanumerically. | "Air Handler" appears before "Elevator Shaft". |
| 7 | Attach a photo to "Air Handler" via Camera; return to Chat with bottom sheet open. | "Air Handler" disappears from the filtered list (it now has a photo). |
| 8 | Turn the toggle OFF. | All items reappear in alphabetical order including "Air Handler". |

---

### Test Case: TC-EDGE-011 — Camera cancelled (no photo taken) — no change to bottom sheet

Field mapping:

- Id: _(leave blank – set by TFS)_
- Work Item Type: Test Case
- Area Path: SpendAndAccounting\AI Team - FAC
- Iteration Path: SpendAndAccounting\PI 26.Q1\Sprint 26.02
- Priority (Microsoft.VSTS.Common.Priority): 3
- Test Type (Custom.TestType): Functional
- Tested By (Custom.TestedBy): Pavan Pavan Kumar
- Tags (System.Tags): FAC-User-Story-2564779, MM-AI, Camera, Cancel, EdgeCase, Mobile

Test Data (single-line):
- Custom.TestData: Task with 3 existing photos; open Camera, take no photo, cancel

Test Data (multiline / payloads):

```text
Custom.TestDataMultiline:
Preconditions: Task has 3 photos for Item A
Action: Tap Photo → Camera → cancel (dismiss camera without taking photo)
Expected: Photo count remains 3, no navigation change beyond returning to Chat
```

Steps (maps to Microsoft.VSTS.TCM.Steps):

| # | Action | Expected Result |
|---|--------|-----------------|
| 1 | Note the current photo count for an Item (e.g., 3 photos). | Photo bottom sheet shows 3 for that item. |
| 2 | Tap Photo button → Camera option. | Camera launches. |
| 3 | Tap Cancel (dismiss the camera without taking any photo). | Camera closes. |
| 4 | Verify the app returns to the Chat screen. | Chat screen is displayed. |
| 5 | Verify the Photo bottom sheet is NOT forcefully expanded (or if it opens, the count has not changed). | Photo count remains 3. No new photo added. |

---

### Test Case: TC-EDGE-012 — Gallery cancelled (no photo selected) — no change to bottom sheet

Field mapping:

- Id: _(leave blank – set by TFS)_
- Work Item Type: Test Case
- Area Path: SpendAndAccounting\AI Team - FAC
- Iteration Path: SpendAndAccounting\PI 26.Q1\Sprint 26.02
- Priority (Microsoft.VSTS.Common.Priority): 3
- Test Type (Custom.TestType): Functional
- Tested By (Custom.TestedBy): Pavan Pavan Kumar
- Tags (System.Tags): FAC-User-Story-2564779, MM-AI, Gallery, Cancel, EdgeCase, Mobile

Test Data (single-line):
- Custom.TestData: Open Gallery, select nothing, tap Cancel

Test Data (multiline / payloads):

```text
Custom.TestDataMultiline:
Preconditions: Item A has 2 photos
Action: Tap Photo → Gallery → cancel/dismiss without selecting
Expected: Photo count remains 2, user returned to Chat
```

Steps (maps to Microsoft.VSTS.TCM.Steps):

| # | Action | Expected Result |
|---|--------|-----------------|
| 1 | Note the current photo count (e.g., Item A = 2 photos). | Photo bottom sheet shows 2. |
| 2 | Tap Photo button → Gallery option. | Device gallery opens. |
| 3 | Dismiss the gallery without selecting any photos (tap Cancel). | Gallery closes. |
| 4 | Verify the app returns to the Chat screen. | Chat screen displayed. |
| 5 | Verify that no change to the photo count or bottom sheet expansion is triggered. | Photo count remains 2. Bottom sheet state is unchanged. |

---

### Test Case: TC-EDGE-013 — Zero items qualify when Required Photos toggle ON (empty state)

Field mapping:

- Id: _(leave blank – set by TFS)_
- Work Item Type: Test Case
- Area Path: SpendAndAccounting\AI Team - FAC
- Iteration Path: SpendAndAccounting\PI 26.Q1\Sprint 26.02
- Priority (Microsoft.VSTS.Common.Priority): 3
- Test Type (Custom.TestType): Functional
- Tested By (Custom.TestedBy): Pavan Pavan Kumar
- Tags (System.Tags): FAC-User-Story-2564779, MM-AI, RequiredPhotos, EmptyState, EdgeCase, Mobile

Test Data (single-line):
- Custom.TestData: Area where all SR Required items already have photos; toggle ON

Test Data (multiline / payloads):

```text
Custom.TestDataMultiline:
Scenario: All items with SR Required flag already have at least 1 photo attached
Action: Turn Required Photos toggle ON
Expected: Empty list or empty state message shown (0 items qualify as yellow)
```

Steps (maps to Microsoft.VSTS.TCM.Steps):

| # | Action | Expected Result |
|---|--------|-----------------|
| 1 | Ensure all items with "SR Required" flag in the Area already have photos attached. | No item is in yellow status. |
| 2 | Turn the Required Photos toggle ON. | Toggle switches to ON. |
| 3 | Observe the item list. | List is empty OR an appropriate empty-state message is displayed (e.g., "All required photos have been taken"). |
| 4 | Verify no items are shown. | Zero items visible in the list. |
| 5 | Turn the toggle OFF. | All items reappear in alphabetical order. |

---

## Summary

| TC ID | Description | Priority | Type |
|-------|-------------|----------|------|
| TC-FUNC-001 | Camera launches outside item-response context | 2 | Functional |
| TC-FUNC-002 | Item name truncated at 75% width with `...` | 2 | Functional |
| TC-FUNC-003 | Camera enforces 25-photo limit | 2 | Functional |
| TC-FUNC-004 | Camera Done → return to Chat, expand bottom sheet, scroll to item | 2 | Functional |
| TC-FUNC-005 | Gallery launches outside item-response context | 2 | Functional |
| TC-FUNC-006 | Gallery Done → return to Chat, expand bottom sheet, scroll to item | 2 | Functional |
| TC-FUNC-007 | Gallery enforces 25-photo limit | 2 | Functional |
| TC-FUNC-008 | Photo bottom sheet count updates after Camera and Gallery | 2 | Functional |
| TC-FUNC-009 | Required Photos toggle OFF: all items alphabetical | 2 | Functional |
| TC-FUNC-010 | Required Photos toggle ON: filter to yellow status, alphanumeric sort | 2 | Functional |
| TC-EDGE-011 | Camera cancelled — no change to bottom sheet | 3 | Edge Case |
| TC-EDGE-012 | Gallery cancelled — no change to bottom sheet | 3 | Edge Case |
| TC-EDGE-013 | Required Photos toggle ON with zero qualifying items (empty state) | 3 | Edge Case |

**Total: 13 Test Cases**
- Priority 2 (Core functional): 10
- Priority 3 (Edge cases): 3
