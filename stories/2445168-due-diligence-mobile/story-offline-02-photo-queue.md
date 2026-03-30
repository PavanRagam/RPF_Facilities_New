# [Mobile DD] Offline Support - Photo Upload Queue

**Parent Feature**: 2445168 - [MM] Due Diligence Restructure  
**Module**: Due Diligence (Mobile)  
**Priority**: High (Phase 1 - Core Parity - Critical Enhancement)

## Story
As a **Due Diligence technician**, I want to **capture photos offline and have them automatically upload when I regain connectivity** so that **I don't lose inspection photos due to poor network conditions**.

## Acceptance Criteria

### Photo Capture Offline
- [ ] When offline, user can still capture photos via camera or select from library
- [ ] Photos saved to device storage immediately (app storage or camera roll)
- [ ] Photo added to local upload queue with status: `pending`
- [ ] Photo thumbnail displays in Item Detail with "Pending upload" badge (cloud icon with up arrow)

### Upload Queue Management
- [ ] Each photo in queue has:
  - `uuid`: Local unique identifier
  - `inspectionItemID`: Item the photo belongs to
  - `localUri`: Device file path
  - `uploadStatus`: `pending` | `uploading` | `uploaded` | `failed`
  - `uploadProgress`: 0-100 (percentage)
  - `retryCount`: Number of upload attempts (max 3)
  - `timestamp`: When photo was captured
  - `fileSize`: Photo file size (for bandwidth estimation)

### Auto-Upload Trigger
Upload queue processes when:
- [ ] Device regains connectivity (immediate trigger)
- [ ] App returns to foreground while online
- [ ] User manually taps "Sync Now" in Sync Queue modal
- [ ] Background fetch task runs (every 15 minutes if online)

### Upload Process
- [ ] Photos upload sequentially (not parallel) to avoid network congestion:
  1. Dequeue oldest pending photo
  2. Compress photo (max 1920x1080, 85% JPEG quality)
  3. Upload via API: `POST /DueDiligence/Inspection/ChecklistImage/{pmeId}/{checklistItemId}`
  4. Update progress on thumbnail (0-100%)
  5. On success: Mark as `uploaded`, store `inspectionImageID`
  6. On failure: Increment `retryCount`, re-add to queue with backoff
- [ ] Batch size: Process max 5 photos per sync cycle (rate limiting)

### Upload Progress Display
- [ ] While uploading, photo thumbnail shows:
  - Circular progress indicator (0-100%)
  - "Uploading..." text overlay
  - Cancel button (X) to cancel current upload and remove from queue
- [ ] Progress updates in real-time as upload proceeds

### Upload Success
- [ ] On successful upload:
  - "Pending upload" badge removed
  - Photo marked as `uploaded` in local DB
  - `inspectionImageID` returned from API stored (for future deletes)
  - Thumbnail shows normally (no badge)
  - Photo removed from upload queue
  - Success logged (for sync status)

### Upload Failure & Retry
- [ ] On upload failure (network error, API error, timeout):
  - Photo status set to `failed`
  - `retryCount` incremented
  - If `retryCount < 3`:
    - Photo re-added to queue with exponential backoff:
      - 1st retry: 5 seconds
      - 2nd retry: 15 seconds
      - 3rd retry: 45 seconds
    - Thumbnail shows "Retrying..." overlay
  - If `retryCount >= 3`:
    - Photo marked as permanently failed
    - Thumbnail shows "Failed" overlay with manual retry button
    - User notified: Toast "Photo upload failed after 3 attempts. Tap to retry manually."

### Manual Retry (Permanently Failed Photos)
- [ ] Permanently failed photos show:
  - "Failed" badge (red X icon)
  - Tap photo → Alert: "Upload failed. Retry now?"
    - "Retry" button: Resets `retryCount` to 0, adds back to queue
    - "Delete" button: Removes from queue and deletes local file
    - "Cancel" button: Closes alert
- [ ] User can retry individual photo or all failed photos via Sync Queue modal

### Upload Queue Display (Sync Queue Modal)
- [ ] Sync Queue modal includes "Photo Uploads" section:
  - List of pending photos: "[Item Name] - 1 photo pending"
  - Upload progress for currently uploading photo: "[Item Name] - Uploading... 47%"
  - Failed photos: "[Item Name] - Upload failed" with "Retry" button
- [ ] Tapping photo in list navigates to Item Detail (to view/manage photo)

### Background Upload (iOS/Android)
- [ ] iOS: Use background fetch or background URL session for upload continuation
- [ ] Android: Use foreground service with notification for upload progress
- [ ] Notification shows:
  - "Uploading DD photos: 3 of 10 complete"
  - Progress bar
  - Tap notification → Opens app to DD tab

### Bandwidth Optimization
- [ ] Photo compression before upload:
  - Max resolution: 1920x1080 (1080p)
  - JPEG quality: 85%
  - Estimated file size: 300-800 KB per photo (vs. 3-5 MB uncompressed)
- [ ] Upload rate limiting: Max 5 photos per sync cycle (avoid server overload)
- [ ] Network type detection:
  - WiFi: Upload all queued photos
  - Cellular: Show alert "Upload [X] photos over cellular data?" (user choice)

### Photo Delete Offline Queue
- [ ] When user deletes photo offline:
  - Photo removed from UI immediately (grayed out)
  - Delete operation added to `offline_photo_deletes` queue
  - On sync: API call `DELETE /DueDiligence/Inspection/DeleteChecklistImage`
- [ ] Delete operations process after all uploads complete (to avoid conflicts)

### Storage Cleanup
- [ ] After successful upload, delete photo from local device storage (optional, configurable)
- [ ] Keep uploaded photos cached for 7 days (for offline viewing)
- [ ] Cleanup job runs on app launch: Remove photos > 7 days old

## Technical Notes

### Local Database (SQLite)
```sql
CREATE TABLE offline_photo_queue (
  uuid TEXT PRIMARY KEY,
  inspectionItemID INTEGER NOT NULL,
  localUri TEXT NOT NULL,
  fileName TEXT NOT NULL,
  fileSize INTEGER NOT NULL,
  uploadStatus TEXT DEFAULT 'pending',
  uploadProgress INTEGER DEFAULT 0,
  inspectionImageID INTEGER,  -- Null until uploaded
  retryCount INTEGER DEFAULT 0,
  timestamp TEXT NOT NULL,
  synced INTEGER DEFAULT 0
);

CREATE INDEX idx_upload_status ON offline_photo_queue(uploadStatus);
CREATE INDEX idx_timestamp ON offline_photo_queue(timestamp);
```

### Redux State
```typescript
{
  dueDiligence: {
    photoQueue: {
      items: Array<{
        uuid: string,
        inspectionItemID: number,
        localUri: string,
        uploadStatus: 'pending' | 'uploading' | 'uploaded' | 'failed',
        uploadProgress: number,
        retryCount: number,
        error: string | null
      }>,
      currentlyUploading: string | null,  // UUID of photo being uploaded
      totalPending: number,
      totalFailed: number
    }
  }
}
```

### Photo Compression
```typescript
import ImageResizer from 'react-native-image-resizer';

async function compressPhoto(uri: string): Promise<string> {
  const resized = await ImageResizer.createResizedImage(
    uri,
    1920,  // maxWidth
    1080,  // maxHeight
    'JPEG',
    85,  // quality
    0,  // rotation
    null,  // outputPath
    true  // keepMeta
  );
  return resized.uri;
}
```

### Upload Worker
```typescript
async function processPhotoQueue() {
  const pendingPhotos = await db.getPendingPhotos(5);  // Batch of 5
  
  for (const photo of pendingPhotos) {
    try {
      // Update status to uploading
      await db.updatePhotoStatus(photo.uuid, 'uploading');
      dispatch(setCurrentlyUploading(photo.uuid));

      // Compress photo
      const compressedUri = await compressPhoto(photo.localUri);

      // Upload with progress callback
      const result = await api.uploadPhoto(
        compressedUri,
        photo.inspectionItemID,
        (progress) => dispatch(updateUploadProgress(photo.uuid, progress))
      );

      // Mark as uploaded
      await db.updatePhotoUploaded(photo.uuid, result.inspectionImageID);
      dispatch(setPhotoUploaded(photo.uuid));

    } catch (error) {
      // Handle failure
      const newRetryCount = photo.retryCount + 1;
      await db.incrementRetryCount(photo.uuid);

      if (newRetryCount < 3) {
        // Schedule retry with backoff
        const backoffDelay = Math.pow(3, newRetryCount) * 5000;  // 5s, 15s, 45s
        setTimeout(() => processPhotoQueue(), backoffDelay);
      } else {
        // Mark as permanently failed
        await db.updatePhotoStatus(photo.uuid, 'failed');
        dispatch(setPhotoFailed(photo.uuid, error.message));
      }
    }
  }
}
```

### Background Upload (iOS)
```typescript
// Use react-native-background-upload
import Upload from 'react-native-background-upload';

const uploadOptions = {
  url: `${API_BASE}/DueDiligence/Inspection/ChecklistImage/${pmeId}/${itemId}`,
  path: photo.localUri,
  method: 'POST',
  type: 'multipart',
  headers: {
    'Authorization': `Bearer ${token}`,
    'Content-Type': 'multipart/form-data'
  },
  field: 'image',
  notification: {
    enabled: true,
    onProgressTitle: 'Uploading DD photos',
    onCompleteTitle: 'Upload complete'
  }
};

Upload.startUpload(uploadOptions).then((uploadId) => {
  // Track upload ID
}).catch((error) => {
  // Handle error
});
```

## Dependencies
- **Story Dependency**: Story 07 (Photo Management) must be complete (captures photos)
- **Related**: Story 08 (Offline Inspection Data) handles item data sync (coordinates with photo sync)
- **Library**: `react-native-image-resizer` for photo compression
- **Library**: `react-native-background-upload` for background upload (iOS)
- **Library**: React Native foreground service library for Android

## Design Notes
- Upload progress uses circular progress indicator (iOS style) or linear (Android)
- "Pending upload" badge uses cloud icon with up arrow (consistent with common mobile patterns)
- "Failed" badge uses red X icon (clear, urgent)
- Background notification uses standard system notification styling

## Test Cases
1. **Capture Photo Offline**: Go offline, capture photo → Photo saved locally, shows "Pending upload" badge
2. **Auto Upload**: Capture photo offline, go back online → Photo auto-uploads within 10 seconds
3. **Upload Progress**: Watch photo upload → Progress indicator updates from 0% to 100%
4. **Upload Success**: Photo uploads successfully → Badge removed, thumbnail shows normally
5. **Upload Failure**: Simulate network error during upload → Shows "Retrying..." after 5 seconds (1st retry)
6. **3rd Retry Failure**: Photo fails 3 times → Shows "Failed" badge, user notified
7. **Manual Retry**: Failed photo, tap "Retry" → Resets retryCount, uploads again
8. **Background Upload**: Start upload, background app → Upload continues, notification shows progress
9. **Cellular Data Alert**: Queue 10 photos, on cellular → Alert "Upload 10 photos over cellular?"
10. **Batch Limit**: Queue 20 photos → Processes 5 at a time (sequential uploads)
11. **Delete Offline**: Delete photo offline → Shows "Pending delete" overlay, queued for API call
12. **Storage Cleanup**: Upload photo, wait 8 days → Photo removed from local storage
13. **Compression**: Upload 12 MP photo → Compressed to ~500 KB before upload (verify)

## Links
- **Mobile DD Documentation**: `tasks/due-diligence-restructure-2445168/mobile-due-diligence-documentation.md` (Section: "Photo Management - Offline Support")
- **iOS Reference**: `repos/Facilities-ios/...` (iOS has no offline support, this is enhancement)
- **API Inventory**: `ai-docs/api-inventory.md` (Photo upload endpoint)
