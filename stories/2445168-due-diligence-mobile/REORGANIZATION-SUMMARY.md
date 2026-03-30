# Story Reorganization Summary - Due Diligence Mobile

**Date**: March 4, 2026  
**Work Item**: 2445168 - [MM] Due Diligence Restructure

## Completed Actions

### Step 1: Offline Stories Renamed (Preserved)
- `story-08-offline-inspection-data.md` → `story-offline-01-data-sync.md`
- `story-09-offline-photo-queue.md` → `story-offline-02-photo-queue.md`

### Step 2: Stories Reorganized with New Numbering

| New Story | Title | Priority | Source | Maps to Spec |
|-----------|-------|----------|--------|--------------|
| story-01 | Navigation & Module Structure | **Critical** | Former story-10 | Technical foundation |
| story-02 | Access Due Diligence Module | **Critical** | NEW | Spec 1.1 |
| story-03 | Active Tab | **High** | Former story-01 | Spec 1.2 |
| story-04 | Inspection List | **High** | Former story-02 | Spec 1.3 |
| story-05 | Completed/Canceled Tab | **High** | NEW | Spec 1.8 |
| story-06 | Prospective Site Detail | **Medium** | NEW | Spec 1.11 |
| story-07 | Inspection Detail Page | **Medium** | NEW | Spec 1.4 |
| story-08 | Perform Unit Inspection | **Medium** | Former story-03 | Spec 1.5 |
| story-09 | Perform Common Area Inspection | **Medium** | Former story-04 | Spec 1.6 |
| story-10 | New Inspection Event | **Medium** | NEW | Spec 1.7 |
| story-11 | New Prospective Site | **Medium** | NEW | Spec 1.9 |
| story-12 | Assign Work Group/Technicians | **Medium** | NEW | Spec 1.10 |
| story-13 | Complete Due Diligence Inspection | **Medium** | NEW | Spec 1.12 |
| story-14 | Cancel Due Diligence Inspection | **Medium** | NEW | Spec 1.13 |
| story-15 | Re-Open Due Diligence Inspection | **Medium** | NEW | Spec 1.15 |

### Step 3: New Story Files Created (9 stories)
All new stories created with:
- Metadata: Area Path, Iteration Path, Launch Project ID
- Priority classifications (Critical/High/Medium)
- Placeholder T-shirt sizes and story points (TBD)
- Acceptance criteria from official spec
- Links to official spec story IDs

### Step 4: Priority Fields Updated (5 existing stories)
Updated priority fields to new classification:
- **Critical**: Framework, navigation, security, module access
- **High**: List/tab views (Active, Inspection List, Completed)
- **Medium**: Detail pages, forms, actions

## Priorities Summary

### Critical (2 stories) — Build First
1. Navigation & Module Structure (framework, Redux, feature flags, permissions)
2. Access Due Diligence Module (entry point, security check)

### High (3 stories) — Build Second
3. Active Tab (property listing)
4. Inspection List (inspection events listing)
5. Completed/Canceled Tab (completed sites listing)

### Medium (10 stories) — Build Third
6. Prospective Site Detail Page
7. Inspection Detail Page
8. Perform Unit Inspection
9. Perform Common Area Inspection
10. New Inspection Event
11. New Prospective Site
12. Assign Work Group/Technicians
13. Complete DD Inspection
14. Cancel DD Inspection
15. Re-Open DD Inspection

## Temp Files Resolution (Completed March 5, 2026)
The following temp files were **DELETED** after architectural review:
- ~~`temp-supporting-checklist.md`~~ (former story-05)
- ~~`temp-supporting-issues.md`~~ (former story-06)
- ~~`temp-supporting-photos.md`~~ (former story-07)

**Decision Rationale**: All acceptance criteria from these temp files were already fully documented in Story 08 (Perform Unit Inspection) and Story 09 (Perform Common Area Inspection):
- Checklist accordion display → Story 08 lines 42-74
- Issue & Quantity fields → Story 08 lines 88-105
- Photo management (upload/delete/viewer) → Story 08 lines 112-137

**No information loss**: Story 08 contains equal or greater detail than the temp files, making them redundant artifacts from an earlier drafting phase.

## Next Steps
1. ✅ Stories reorganized with new numbering (01-15)
2. ✅ New story files created for missing spec requirements
3. ✅ Priority fields updated across all stories
4. ✅ Temp file organizational decision completed (DELETED)
5. ⏳ Pending: Significant changes to each story (per user request)
6. ⏳ Pending: Complete T-shirt sizing and story point estimates
7. ⏳ Pending: Rewrite all stories in new template format
