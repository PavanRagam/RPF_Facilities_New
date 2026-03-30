# User Story: DD Inspection Detail View

**Title**: DD Inspection Detail View (Due Diligence Module)  
**Parent Feature**: 2445168 - [MM] Due Diligence Restructure  
**Area Path**: SpendAndAccounting\Spend ART\Facilities Plus Program\Mavericks  
**Iteration Path**: SpendAndAccounting\PI 26.Q2  
**Launch Project ID**: 2607N-PA  
**Priority**: Medium  
**T-shirt Size**: M  
**Story Points**: 13

## Description

### As a Facilities technician
### I want to view details of a DD inspection event
### So that I can see inspection status, checklist info, photo count, and continue or re-open the inspection

This story implements the detail view screen for an individual DD inspection, showing inspection metadata and providing actions to continue (if in progress) or re-open (if completed).

## Acceptance Criteria

### Screen Structure & Navigation
- [ ] InspectionDetailScreen component at `src/screens/dueDiligence/InspectionDetailScreen.tsx`
- [ ] Navigation from DueDiligenceSiteInspectionsScreen: Inspection card tap passes `{ inspectionId:number }`
- [ ] Screen title: Inspection number `${inspectionNumber}`
- [ ] Back button returns to DueDiligenceSiteInspectionsScreen
- [ ] Header subtitle: `${siteName}` (breadcrumb context)

### Data Fetching (TanStack Query)
- [ ] Custom hook `useInspectionDetail` at `src/hooks/dueDiligence/useInspectionDetail.ts`
- [ ] Hook uses `useQuery` with queryKey: `['dueDiligence', 'inspectionDetail', inspectionId]`
- [ ] Query calls `dueDiligenceService.getInspectionDetail(inspectionId)`
- [ ] StaleTime: 5 minutes (300000ms)
- [ ] AsyncStorage persistence via query-async-storage-persister
- [ ] Loading state: Shows ActivityIndicator while `isLoading === true`
- [ ] Error handling: Shows error message with retry button on failure

### Inspection Information Display
- [ ] Section header: `t('due_diligence.inspection_information', 'Inspection Information')` with `themeStyles.sectionHeaderText`
- [ ] Location: `${buildingName} - Unit ${unitNumber}` OR `${commonAreaName}` with `themeStyles.h2`
- [ ] Checklist Name: `${checklistName}` (e.g., "Unit Inspection", "Common Area Inside Inspection") with `themeStyles.body`
- [ ] Status: Badge showing status (Blue: New, Yellow: In Progress, Green: Completed)
- [ ] Created Date: `t('due_diligence.created', 'Created')`: `formatDate(createDate, 'MM/DD/YYYY')`
- [ ] Completed Date (if status = Completed): `t('due_diligence.completed', 'Completed')`: `formatDate(completeDate, 'MM/DD/YYYY')`
- [ ] Photo Count: Icon (name: 'camera') + count (e.g., `"5 photos"`) with badge styling
- [ ] Occupied Indicator (unit inspections only): Green chip "Occupied" or Gray chip "Vacant"

### Action Buttons (Status-Dependent)
- [ ] **If status = New or In Progress**:
  - Primary button: `t('due_diligence.continue_inspection', 'Continue Inspection')`
  - Button tap navigates to PerformInspectionScreen (Story 08/09) with `{ inspectionId }`
- [ ] **If status = Completed**:
  - Secondary button (outlined): `t('due_diligence.reopen_inspection', 'Re-open Inspection')`
  - Button tap shows confirmation Alert:
    - Title: `t('due_diligence.reopen_confirm_title', 'Re-open Inspection?')`
    - Message: `t('due_diligence.reopen_confirm_message', 'You can update checklist selections and add photos.')`
    - Buttons: "Cancel" (dismisses), "Re-open" (calls API then navigates to PerformInspectionScreen)
  - API call: `POST /Onesite/DueDiligence/Inspection/{inspectionId}/Reopen`
  - On success: Show toast "Inspection re-opened", navigate to PerformInspectionScreen
  - On error: Show error Alert with API error message

### Notes Display (Optional)
- [ ] If inspection has notes field (non-null, non-empty): Display section
- [ ] Section header: `t('due_diligence.notes', 'Notes')` with `themeStyles.sectionHeaderText`
- [ ] Notes text: `${notes}` with `themeStyles.body`, multiline, left-aligned

### Offline Support (Online-Only Module)
- [ ] Cached inspection detail from AsyncStorage displays while offline (TanStack Query automatic)
- [ ] "Continue Inspection" button enabled offline (navigates to cached checklist data)
- [ ] "Re-open Inspection" button disabled offline (requires API call)
- [ ] Tapping re-open while offline shows Alert dialog: `t('due_diligence.offline_error_title')` / `t('due_diligence.reopen_offline_message')`

### Translation Keys Required
- [ ] `due_diligence.inspection_information`
- [ ] `due_diligence.created`
- [ ] `due_diligence.completed`
- [ ] `due_diligence.photo_count`
- [ ] `due_diligence.occupied`
- [ ] `due_diligence.vacant`
- [ ] `due_diligence.notes`
- [ ] `due_diligence.continue_inspection`
- [ ] `due_diligence.reopen_inspection`
- [ ] `due_diligence.reopen_confirm_title`
- [ ] `due_diligence.reopen_confirm_message`
- [ ] `due_diligence.reopen_success`
- [ ] `due_diligence.reopen_offline_message`

## Non-functional Requirements

### UX Expectations
- Screen layout uses ScrollView with sections (Inspection Information, Notes if present)
- Section headers use consistent styling (`themeStyles.sectionHeaderText`)
- Status badge follows consistent color scheme (match site status badges)
- Action buttons fixed at bottom (not scrolling with content)
- Re-open confirmation Alert follows iOS/Android platform patterns
- Photo count displays camera icon with number badge

### Dependencies
- Story 04 (Inspection List) must be complete: Navigation source
- Story 01 (Navigation & Module Structure) must be complete: DueDiligenceStackNavigator includes InspectionDetail screen
- Stories 08-09 (Perform Inspection): Navigation destination for Continue/Re-open actions
- dueDiligenceService.ts API methods: getInspectionDetail(inspectionId), reopenInspection(inspectionId)
- Translation keys added to i18n files
- DueDiligenceStackParamList types include: InspectionDetail ({ inspectionId: number }), PerformInspection ({ inspectionId: number, checklistName: string })

### Edge Cases
- Inspection with status = New (never started): "Continue Inspection" button starts checklist from beginning
- Inspection with status = In Progress (partial completion): "Continue Inspection" button resumes at last saved state
- Inspection fetched successfully but has null photo count: Display "0 photos"
- Unit inspection with isOccupied === null: Default to "Vacant" chip
- Re-open API call fails: Error Alert shows API error message, stays on detail screen
- User taps re-open offline: Alert dialog shows error, stays on detail screen
- Permission revoked while on screen: Query fails, error handler shows message, back button navigates to previous screen
- Screen unmounts during data fetch: TanStack Query cancels request automatically

## Links

### Depends On
- [Story 01 - Navigation & Module Structure](story-01-navigation-module-structure.md)
- [Story 04 - Inspection List for Selected Site](story-04-inspection-list.md)

### Enables
- [Story 08 - Perform Unit Inspection](story-08-perform-unit-inspection.md) (via Continue/Re-open buttons)
- [Story 09 - Perform Common Area Inspection](story-09-perform-common-area-inspection.md) (via Continue/Re-open buttons)

### Codebase References
- API GET: `/Onesite/DueDiligence/InspectionDetail/{inspectionId}` (returns inspection detail object)
- API POST: `/Onesite/DueDiligence/Inspection/{inspectionId}/Reopen` (re-opens completed inspection, returns success)

## Mockups & Designs

### Inspection Detail Layout (In Progress)
```
┌─────────────────────────────────┐
│ < #INS-12345                    │  Header with inspection number
│   Oak Ridge Apartments          │  Subtitle: site name
├─────────────────────────────────┤
│ INSPECTION INFORMATION          │  Section header
│                                 │
│ Building A - Unit 101           │  Location (h2)
│ Unit Inspection                 │  Checklist name (body)
│ Status: [In Progress]           │  Yellow badge
│ Created: 01/15/2025             │  (body text)
│ 📷 5 photos                     │  Camera icon + count
│ [Occupied]                      │  Green chip (units only)
│                                 │
├─────────────────────────────────┤
│ [  Continue Inspection  ]       │  Primary CTA button (fixed bottom)
└─────────────────────────────────┘
```

### Inspection Detail Layout (Completed)
```
┌─────────────────────────────────┐
│ < #INS-12345                    │  Header with inspection number
│   Oak Ridge Apartments          │  Subtitle: site name
├─────────────────────────────────┤
│ INSPECTION INFORMATION          │  Section header
│                                 │
│ Pool Area                       │  Location (h2)
│ Common Area Inside Inspection   │  Checklist name (body)
│ Status: [Completed]             │  Green badge
│ Created: 01/15/2025             │  (body text)
│ Completed: 01/16/2025           │  (body text)
│ 📷 2 photos                     │  Camera icon + count
│                                 │
│ NOTES                           │  Section header (if notes exist)
│                                 │
│ Pool area shows minor wear...   │  Notes text (body, multiline)
│                                 │
├─────────────────────────────────┤
│ [  Re-open Inspection  ]        │  Secondary button (outlined, fixed bottom)
└─────────────────────────────────┘
```

### Re-open Confirmation Alert
```
┌─────────────────────────────────┐
│ Re-open Inspection?             │  Title
│                                 │
│ You can update checklist        │  Message
│ selections and add photos.      │
│                                 │
│       [Cancel]  [Re-open]       │  Buttons
└─────────────────────────────────┘
```
