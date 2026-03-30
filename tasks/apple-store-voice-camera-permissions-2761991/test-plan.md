# Test Plan — [MM] Apple Store Submission: Updates to Voice and Camera Permissions

**Work Item:** 2761991 (User Story)  
**Area Path:** SpendAndAccounting\Spend ART\Facilities Plus Program\Mavericks  
**Iteration Path:** SpendAndAccounting\PI 25.Q1  
**State:** Test in Progress  

## Scope

This test plan covers the updated permission prompts and flow for Voice (Microphone) and Camera permissions in the Maintenance Management iOS app. The story has 3 sections:

1. **Voice Permission for AI Inspection Interactions** — When accessing the Inspection AI Agent, the app must check microphone access and show a "Voice Interaction Unavailable" dialog if denied.
2. **Voice Permission for SR Agent Interactions** — Same behavior for the SR (Service Request) Agent.
3. **Camera Permission** — When accessing the Camera from any screen, the app must check camera access and show a "Camera Unavailable" dialog if denied.

**Key Requirements:**
- Users must not reach the Agent interaction until they grant microphone permission.
- Custom dialog with "Cancel" and "Open Settings" replaces the default blocked-state screens.
- On iOS, once "Don't Allow" is tapped, the system dialog cannot be shown again (Apple design). "Open Settings" should navigate to device settings.
- Full uninstall/reinstall is required to reset all app permissions for testing.

## Prerequisites

- iOS device with Maintenance Management app (fresh install or uninstall/reinstall to reset permissions)
- Property with AI enabled for Inspection/SR Agent testing
- Valid user credentials with appropriate access
- Access to device Settings to toggle permissions

## Test Scenarios

### Section 1.0 — Voice Permission for AI Inspection Interactions
- [x] TC-001: Mic already granted → Inspection Agent accessible via Start Voice Inspection
- [x] TC-002: First-time mic prompt → Allow → Inspection Agent loads
- [x] TC-003: First-time mic prompt → Don't Allow → "Voice Interaction Unavailable" dialog
- [x] TC-004: Cancel on dialog → Returns to correct origin screen
- [x] TC-005: Open Settings on dialog → Re-displays mic permission / navigates to device settings

### Section 2.0 — Voice Permission for SR Agent Interactions
- [x] TC-006: Mic already granted → SR Agent accessible via Lumina button
- [x] TC-007: Mic denied → "Voice Interaction Unavailable" dialog for SR Agent
- [x] TC-008: Cancel on dialog → Returns to Manual Create SR wizard
- [x] TC-009: Open Settings → Re-displays mic permission / navigates to device settings
- [x] TC-010: Both SR Agent entry paths verify mic permission

### Section 3.0 — Camera Permission
- [x] TC-011: Camera already granted → Camera launches from SR Detail
- [x] TC-012: First-time camera prompt → Don't Allow → "Camera Unavailable" dialog
- [x] TC-013: Camera Unavailable dialog → Cancel returns to previous screen
- [x] TC-014: Camera Unavailable dialog → Open Settings navigates to camera settings
- [x] TC-015: Camera permission checked from all 6 entry points
- [x] TC-016: Second denial → Same "Camera Unavailable" dialog (not old screens)

### Cross-cutting / Edge Cases
- [x] TC-017: iOS — Open Settings after Don't Allow navigates to app settings (not system prompt)
- [x] TC-018: Permission granted via device Settings mid-session
- [x] TC-019: Permission revoked via device Settings mid-session
- [x] TC-020: Full uninstall/reinstall resets all permissions

## Data / Environments

- Primary project: SpendAndAccounting
- Area Path: SpendAndAccounting\Spend ART\Facilities Plus Program\Mavericks
- Iteration Path: SpendAndAccounting\PI 25.Q1
- Platform: iOS (primary focus for Apple Store submission)
- App: Maintenance Management (MM)

## Exit Criteria

- All 20 Test Cases created and linked to User Story 2761991.
- All Test Cases executed or explicitly deferred with rationale.
- No open Critical/Major defects against in-scope scenarios.
