# Mobile Due Diligence - User Stories

**Parent Feature**: [2445168 - [MM] Due Diligence Restructure]  
**Epic**: Mobile Due Diligence Implementation  
**Target App**: `facilities-rn-mobile` (React Native)

---

## Overview

This folder contains user stories for implementing **Due Diligence inspection support in the React Native mobile app**. The goal is functional parity with the iOS legacy implementation, plus offline-first enhancements.

### Key Design Decisions
- **Separate Module**: DD implemented as first-class module alongside Service Requests and Inspections (no link between DD and regular inspections)
- **iOS Parity**: Follow iOS patterns for scope: property creation desktop-only, SR generation desktop-only, fixed 3 inspection types (Unit, Common Inside, Common Outside), isOccupied hard-coded to `true`
- **Offline-First**: Critical enhancement over iOS—full offline support for inspections and photos with sync queue

### Documentation
- **Detailed Requirements**: `tasks/due-diligence-restructure-2445168/mobile-due-diligence-documentation.md` (iOS baseline, 850+ lines)
- **Desktop/Web Requirements**: `tasks/due-diligence-restructure-2445168/new-desktop-due-diligence-requirements.md` (separate scope)

---

## User Stories

### Phase 1: Core Parity (MVP)

| Story | Title | Priority | Dependencies |
|-------|-------|----------|--------------|
| **01** | [Property List View](story-01-property-list.md) | High | Feature flag, navigation |
| **02** | [Inspection List View](story-02-inspection-list.md) | High | Story 01 |
| **03** | [Create Unit Inspection](story-03-create-unit-inspection.md) | High | Story 02 |
| **04** | [Create Common Area Inspection](story-04-create-common-area-inspection.md) | High | Story 02 |
| **05** | [Perform Inspection Checklist View](story-05-perform-inspection-checklist.md) | High | Stories 02-04 |
| **06** | [Item Detail - Issue & Quantity](story-06-item-detail-issue-quantity.md) | High | Story 05 |
| **07** | [Item Detail - Photo Management](story-07-item-detail-photos.md) | High | Story 05 |
| **08** | [Offline Support - Inspection Data Sync](story-08-offline-inspection-data.md) | High | Stories 01-07 |
| **09** | [Offline Support - Photo Upload Queue](story-09-offline-photo-queue.md) | High | Story 07 |
| **10** | [Navigation & Module Structure](story-10-navigation-module-structure.md) | High | Foundation (first) |

**Total Stories (Phase 1)**: 10

---

## Story Workflow

### Implementation Order
1. **Story 10** (Navigation & Module Structure) - Foundation first
2. **Story 01** (Property List) - Entry point
3. **Story 02** (Inspection List) - Navigation from properties
4. **Stories 03-04** (Create Inspections) - Can be parallel
5. **Story 05** (Perform Inspection Checklist) - Core workflow
6. **Stories 06-07** (Item Detail) - Can be parallel (same screen, different sections)
7. **Stories 08-09** (Offline Support) - Enhancement layer, can be parallel

### Dependency Graph
```
Story 10 (Navigation/Foundation)
  ↓
Story 01 (Property List)
  ↓
Story 02 (Inspection List)
  ↓ ↓
Story 03   Story 04
(Unit Insp.)(Common Insp.)
  ↓ ↓
Story 05 (Perform Inspection)
  ↓ ↓
Story 06   Story 07
(Issue)    (Photos)
  ↓ ↓
Story 08   Story 09
(Offline Data)(Offline Photos)
```

---

## Key Features by Story

| Feature | Stories |
|---------|---------|
| **Property Management** | 01 |
| **Inspection Creation** | 03, 04 |
| **Inspection Execution** | 05, 06, 07 |
| **Offline Support** | 08, 09 |
| **Navigation & Architecture** | 10 |

---

## Acceptance Criteria Summary

### Must-Have (Phase 1)
- ✅ View active/completed properties with search, filter, pagination (Story 01)
- ✅ View inspections for property (Story 02)
- ✅ Create unit inspections (building/unit selection) (Story 03)
- ✅ Create common area inspections (inside/outside, description) (Story 04)
- ✅ Perform inspection with hierarchical checklist (locations → items) (Story 05)
- ✅ Add issue/quantity/notes to items (Story 06)
- ✅ Capture/upload/delete photos (max 10 per item) (Story 07)
- ✅ Mark inspection complete / reopen (Story 05)
- ✅ Offline data persistence & sync queue (Story 08)
- ✅ Offline photo capture & upload queue (Story 09)
- ✅ DD as separate navigation tab (Story 10)
- ✅ Feature flag gating (`dueDiligenceModule`)
- ✅ Permission check (`canViewDueDiligence`)

### Out of Scope (Desktop/Web)
- Property creation (desktop-only)
- SR generation from failed items (desktop-only)
- CSV import (desktop-only)
- Expanded checklist types (future desktop enhancement)

---

## Technical Architecture

### React Native Module Structure
```
src/
├── screens/dueDiligence/        # All DD screens (6 screens)
├── components/dueDiligence/     # DD-specific components
├── hooks/dueDiligence/          # DD custom hooks
├── services/dueDiligence/       # API service, offline storage
├── store/slices/                # Redux slices (6 slices)
├── models/dueDiligence/         # TypeScript interfaces
└── navigation/                  # DD stack navigator
```

### Redux State Structure
```typescript
{
  dueDiligence: {
    properties: { active, completed, filters },
    inspections: { byPropertyId },
    inspectionDetails: { byInspectionId },
    photos: { byItemId, uploadQueue },
    offline: { syncQueue, status },
    photoQueue: { items, progress }
  }
}
```

### API Endpoints (15+)
All endpoints at `/Onesite/DueDiligence/*`:
- Properties: GET `/ActiveProperties`, `/CompletedProperties`
- Inspections: GET `/Property/{id}/Inspections`, `/Inspection/{id}/Detail`
- Create: POST `/Property/Building/UnitInspection`, `/CommonAreaInsideInspection`, `/CommonAreaOutsideInspection`
- Items: POST `/Inspection/{id}/Location/{id}/Item`
- Photos: POST `/Inspection/ChecklistImage/...`, DELETE `/DeleteChecklistImage`
- Status: PUT `/Inspection/{id}/MarkComplete`, `/Reopen`

---

## Success Metrics

### Phase 1 (iOS Parity + Offline)
- **Functional Parity**: 25/25 iOS baseline features implemented (see mobile-due-diligence-documentation.md validation checklist)
- **Offline Support**: 100% of inspection workflows work offline with sync queue
- **Performance**: Property list loads < 2s, inspection detail loads < 1s
- **Photo Management**: Max 10 photos per item enforced, compression to < 800 KB/photo
- **Sync Reliability**: 99%+ sync success rate, auto-retry with exponential backoff

### Quality Targets
- **Unit Test Coverage**: > 80% for Redux slices, hooks, services
- **E2E Tests**: Critical paths covered (property → inspection → item → photo)
- **Accessibility**: All screens WCAG AA compliant (screen reader support, contrast ratios)
- **Crash-Free Rate**: > 99.5% (Firebase Crashlytics)

---

## Testing Strategy

### Unit Tests
- Redux slices: Actions, reducers, selectors
- Services: API calls (mocked), offline storage
- Hooks: Custom hooks with `@testing-library/react-hooks`

### Integration Tests
- Navigation: Screen transitions, deep linking
- Offline sync: Queue processing, retry logic
- Photo management: Upload, delete, compression

### E2E Tests (Detox)
- **Happy Path**: Property list → Create inspection → Perform inspection → Add item details → Capture photo → Mark complete
- **Offline Path**: Go offline → Update item → Capture photo → Go online → Verify sync
- **Edge Cases**: Max 10 photos, search no results, empty states

### Manual QA
- Cross-device testing: iPhone (iOS 15+), Android (API 28+)
- Network conditions: WiFi, cellular, offline, intermittent
- Permissions: Camera, photo library
- Accessibility: VoiceOver (iOS), TalkBack (Android)

---

## Rollout Plan

### Phase 1: Internal Pilot (SAT Environment)
- **Audience**: QA team, 5 pilot properties
- **Duration**: 2 weeks
- **Feature Flag**: `dueDiligenceModule = true` (SAT, pilot users only)
- **Success Criteria**: All 10 stories validated, no critical bugs

### Phase 2: Limited Production (10% Rollout)
- **Audience**: 10% of users with DD permission
- **Duration**: 2 weeks
- **Feature Flag**: Gradual rollout 10%
- **Monitoring**: Crashlytics, API error rates, sync failures
- **Rollback**: Disable feature flag if crash rate > 0.5%

### Phase 3: Full Production (100% Rollout)
- **Audience**: All users with DD permission
- **Duration**: Ongoing
- **Feature Flag**: 100% enabled
- **Support**: In-app help documentation, training videos

---

## Open Questions / Risks

### Known Risks
1. **Offline Conflict Resolution**: If item updated on server while user has pending offline changes, server wins (data loss). Mitigation: Warn user with conflict alert.
2. **Photo Storage Limits**: 100 photo queue limit may be insufficient for users with extended offline periods. Mitigation: Monitor usage, increase limit if needed.
3. **API Performance**: Pagination with large property counts (1000+) may be slow. Mitigation: Server-side optimization, client-side caching.

### Technical Debt
- **iOS Deprecation**: When RN DD reaches parity, iOS app can be deprecated (effort savings)
- **Codebase Consistency**: DD module sets pattern for future modules (e.g., Asset Inspections)

---

## Additional Resources

### Documentation
- [Mobile DD Documentation](../tasks/due-diligence-restructure-2445168/mobile-due-diligence-documentation.md) - iOS baseline, 850+ lines
- [Desktop DD Requirements](../tasks/due-diligence-restructure-2445168/new-desktop-due-diligence-requirements.md) - Desktop/web scope
- [API Inventory](../ai-docs/api-inventory.md) - All Facilities API endpoints
- [Workflow Orchestration](../ai-docs/workflow-orchestration.md) - Dev process guidelines

### Code References
- **iOS Source**: `repos/Facilities-ios/Inspections/...` (legacy implementation)
- **RN Target**: `repos/facilities-rn-mobile/src/` (new implementation)

### Team Contacts
- **Product Owner**: [TBD]
- **Senior Dev**: Josh Kenaley (Feature 2445168 owner)
- **QA Lead**: [TBD]
- **Mobile Lead**: [TBD]

---

**Last Updated**: 2024-01-XX  
**Status**: Stories Defined, Ready for Estimation
