# [Mobile DD] Offline Support - Inspection Data Sync

**Parent Feature**: 2445168 - [MM] Due Diligence Restructure  
**Module**: Due Diligence (Mobile)  
**Priority**: High (Phase 1 - Core Parity - Critical Enhancement)

## Story
As a **Due Diligence technician**, I want to **perform inspections offline and sync data when I regain connectivity** so that **I can work in areas with poor or no internet access without losing data**.

## Acceptance Criteria

### Offline Detection
- [ ] App detects online/offline status using native network listeners
- [ ] Visual indicator in header:
  - **Online**: Green dot + "Online" badge (or no indicator, default assumption)
  - **Offline**: Red dot + "Offline" badge (always visible when offline)
- [ ] Status persists across all DD screens

### Cached Data Access (Offline Read)
- [ ] When offline, user can view:
  - Property list (cached from last online session)
  - Inspection list for property (cached)
  - Inspection checklist (cached)
  - Item details (cached)
  - Photos (cached locally)
- [ ] Each cached screen shows timestamp: "Last updated: [timestamp]" (e.g., "Last updated: Today at 2:34 PM")
- [ ] Refresh/reload disabled when offline (shows tooltip: "Connect to internet to refresh")

### Offline Write Operations
Allowed offline:
- [ ] Update item issue & quantity (Story 06)
- [ ] Add notes to item
- [ ] Capture photos (Story 07)
- [ ] Delete photos (queued for sync)

**NOT allowed offline** (per design decision):
- [ ] Creating new inspections (requires API call)
- [ ] Marking inspection complete
- [ ] Reopening inspection
- [ ] Creating new properties (desktop-only anyway)

### Offline Data Storage
- [ ] All write operations saved to local SQLite database:
  - Table: `offline_inspection_updates` (item updates)
    - Columns: `uuid`, `inspectionId`, `inspectionItemID`, `serviceIssueID`, `itemQuantity`, `notes`, `timestamp`, `synced`
  - Table: `offline_photo_queue` (photo uploads)
    - Columns: `uuid`, `inspectionItemID`, `localUri`, `uploadStatus`, `timestamp`, `synced`
  - Table: `offline_photo_deletes` (photo deletions)
    - Columns: `uuid`, `inspectionImageID`, `inspectionItemID`, `timestamp`, `synced`

### Pending Sync Queue Display
- [ ] When offline changes exist, show "Pending Sync" banner at top of DD tab:
  - Text: "You have [X] pending changes. They will sync when you're back online."
  - Badge color: Yellow background, black text
  - Tapping banner opens "Sync Queue" modal showing:
    - List of pending changes: "[Item Name] - Issue & Quantity updated"
    - List of pending photo uploads: "[Item Name] - 2 photos pending upload"
    - List of pending photo deletes: "[Item Name] - 1 photo pending delete"
    - Manual "Sync Now" button (if back online)

### Sync Trigger (Online)
Auto-sync triggers when:
- [ ] Device regains connectivity (automatic background sync)
- [ ] User taps "Sync Now" button in Sync Queue modal (manual)
- [ ] User navigates to Property List and pulls to refresh (manual)

### Sync Process
- [ ] Sync executes in order:
  1. Item updates (POST `/DueDiligence/Inspection/{id}/Location/{id}/Item`)
  2. Photo uploads (POST `/DueDiligence/Inspection/ChecklistImage/...`)
  3. Photo deletes (DELETE `/DueDiligence/Inspection/DeleteChecklistImage`)
- [ ] Each operation marked as `synced=true` in local DB after success
- [ ] Failed operations remain in queue with retry count
- [ ] Max 3 retry attempts per operation (exponential backoff: 5s, 15s, 45s)

### Sync Success
- [ ] On successful sync:
  - "Pending Sync" banner disappears
  - Shows success toast: "All changes synced successfully"
  - Cached data refreshed from API (pull latest inspection detail)
  - Sync queue cleared from local DB

### Sync Partial Failure
- [ ] If some operations fail but others succeed:
  - "Pending Sync" banner updates count (e.g., "[2] pending changes")
  - Shows toast: "3 changes synced, 2 failed. Tap to retry."
  - Failed operations remain in queue
  - Tapping toast opens Sync Queue modal with failed items highlighted

### Sync Conflict Resolution
- [ ] If item was updated on server since cached version:
  - **Server Wins** strategy: Server data overwrites local changes
  - Show conflict alert: "This item was updated by another user. Your changes will be overwritten. Continue?"
  - User can cancel sync for that item (keeps in queue) or proceed (loses local changes)
  - Conflict resolution logged for debugging

### Offline Indicator on Items
- [ ] Items with pending offline changes show "Pending sync" badge:
  - Small yellow dot next to item name in checklist
  - In Item Detail: Yellow banner at top: "Changes pending sync"
- [ ] Photos with pending upload show "Pending upload" badge (small cloud icon with up arrow)

### Cache Expiration
- [ ] Cached data expires after 24 hours offline
- [ ] Expired cache shows warning: "Data may be outdated. Connect to internet to refresh."
- [ ] User can still view expired cache (read-only)

### Offline Storage Limits
- [ ] Local photo storage limited to 100 photos (device storage protection)
- [ ] If limit reached, show alert: "Local storage full. Please connect to internet to sync photos."
- [ ] Sync queue limited to 500 pending operations (device storage protection)

## Technical Notes

### Network Detection
```typescript
import NetInfo from '@react-native-community/netinfo';

NetInfo.addEventListener(state => {
  dispatch(setOnlineStatus(state.isConnected));
  if (state.isConnected && hasPendingSync()) {
    dispatch(syncOfflineQueue());
  }
});
```

### Local Database Schema (SQLite)
```sql
CREATE TABLE offline_inspection_updates (
  uuid TEXT PRIMARY KEY,
  inspectionId INTEGER NOT NULL,
  locationId INTEGER NOT NULL,
  inspectionItemID INTEGER NOT NULL,
  serviceIssueID INTEGER,
  serviceIssueName TEXT,
  itemQuantity INTEGER,
  notes TEXT,
  timestamp TEXT NOT NULL,
  synced INTEGER DEFAULT 0,
  retryCount INTEGER DEFAULT 0
);

CREATE TABLE offline_photo_queue (
  uuid TEXT PRIMARY KEY,
  inspectionItemID INTEGER NOT NULL,
  localUri TEXT NOT NULL,
  uploadStatus TEXT DEFAULT 'pending',
  timestamp TEXT NOT NULL,
  synced INTEGER DEFAULT 0,
  retryCount INTEGER DEFAULT 0
);

CREATE TABLE offline_photo_deletes (
  uuid TEXT PRIMARY KEY,
  inspectionImageID INTEGER NOT NULL,
  inspectionItemID INTEGER NOT NULL,
  timestamp TEXT NOT NULL,
  synced INTEGER DEFAULT 0,
  retryCount INTEGER DEFAULT 0
);
```

### Redux State
```typescript
{
  dueDiligence: {
    offline: {
      isOnline: boolean,
      pendingSyncCount: number,
      syncInProgress: boolean,
      lastSyncAttempt: string | null,
      syncErrors: Array<{ uuid: string, error: string }>,
      cacheTimestamps: {
        properties: string,
        inspections: { [propertyId: number]: string },
        inspectionDetails: { [inspectionId: number]: string }
      }
    }
  }
}
```

### Sync Queue Processor
```typescript
async function syncOfflineQueue() {
  const itemUpdates = await db.getUnsyncedItemUpdates();
  const photoUploads = await db.getUnsyncedPhotoUploads();
  const photoDeletes = await db.getUnsyncedPhotoDeletes();

  // Process item updates
  for (const update of itemUpdates) {
    try {
      await api.updateInspectionItem(update);
      await db.markSynced(update.uuid);
    } catch (error) {
      await db.incrementRetryCount(update.uuid);
      if (update.retryCount >= 3) {
        // Log failure, notify user
      }
    }
  }

  // Process photo uploads
  for (const photo of photoUploads) {
    try {
      const result = await api.uploadPhoto(photo);
      await db.markSynced(photo.uuid, result.inspectionImageID);
    } catch (error) {
      await db.incrementRetryCount(photo.uuid);
    }
  }

  // Process photo deletes
  for (const deleteOp of photoDeletes) {
    try {
      await api.deletePhoto(deleteOp);
      await db.markSynced(deleteOp.uuid);
    } catch (error) {
      await db.incrementRetryCount(deleteOp.uuid);
    }
  }
}
```

## Dependencies
- **Story Dependency**: Stories 01-07 (all inspection workflows) must support offline mode
- **Library**: `@react-native-community/netinfo` for network detection
- **Library**: `react-native-sqlite-storage` or `realm` for local database
- **Follows**: Story 10 (Photo Upload Queue) for photo-specific sync

## Design Notes
- "Offline" badge uses red dot + text in header (iOS status bar style)
- "Pending Sync" banner uses yellow background (warning color)
- Sync Queue modal uses bottom sheet pattern (iOS) or full-screen modal (Android)
- Conflict resolution alert uses native alert dialog (clear, urgent)

## Test Cases
1. **Go Offline**: Turn off WiFi/cellular → "Offline" badge appears in header
2. **Cached Data**: Offline, view property list → Shows cached data with "Last updated" timestamp
3. **Offline Update**: Offline, update item issue → Saved locally, "Pending sync" badge on item
4. **Offline Photo**: Offline, capture photo → Saved locally, "Pending upload" badge on photo
5. **Sync Trigger Auto**: Update item offline, turn WiFi back on → Auto-syncs within 5 seconds
6. **Sync Trigger Manual**: Tap "Sync Now" in Sync Queue modal → Immediately syncs pending changes
7. **Sync Success**: All pending changes sync successfully → "Pending Sync" banner disappears, success toast
8. **Sync Partial Failure**: 3 item updates, 2 succeed, 1 fails → Banner shows "1 pending change", toast "2 synced, 1 failed"
9. **Sync Conflict**: Item updated on server, user has pending local change → Conflict alert, server wins on proceed
10. **Cache Expiration**: Cache data for 25 hours → Shows "Data may be outdated" warning
11. **Retry Limit**: Operation fails 3 times → Removed from auto-sync, shown in "Failed" section of Sync Queue modal
12. **Storage Limit**: Queue 100 photos → 101st photo shows "Local storage full" alert

## Links
- **Mobile DD Documentation**: `tasks/due-diligence-restructure-2445168/mobile-due-diligence-documentation.md` (Section: "Design Decisions - Offline Support")
- **Offline Architecture Doc**: (To be created) Technical design for offline-first architecture
- **API Inventory**: `ai-docs/api-inventory.md` (All DD endpoints must handle idempotent updates for retry logic)
