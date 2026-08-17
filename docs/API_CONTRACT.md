# API Contract

This defines the backend contract Signora expects. **The backend does not exist yet** — every endpoint here is currently served by `Fake*RemoteDataSource` in `core:network` (see `docs/ARCHITECTURE.md`). When a real backend is built to this contract, only the Hilt bindings in `core/network/src/main/.../di/RemoteDataSourceModule.kt` need to change — nothing else in the app.

## Conventions

- **Base URL**: `https://api.signora.example.com/v1/` (versioned path prefix — a breaking change bumps to `/v2/`, old clients keep working against `/v1/` until upgraded).
- **Auth**: `Authorization: Bearer <deviceAuthToken>` on every endpoint except `POST /devices/register`. The token is issued by `register` and persisted via `core:security`'s `SecureStorage`.
- **Content-Type**: `application/json; charset=utf-8` for all requests/responses.
- **Errors**: non-2xx responses return an `ApiErrorResponse` body:
  ```json
  { "code": "UNAUTHORIZED", "message": "Device token is invalid or expired" }
  ```
- **Pagination**: `GET /content` and `GET /playlists` accept `?page=0&pageSize=50` (defaults shown); response wraps the array as `{ "items": [...], "page": 0, "pageSize": 50, "totalItems": 4 }`. `GET /schedules` and `GET /sync/manifest` are not paginated — a device's schedule/manifest set is expected to stay small.
- **Timestamps**: epoch milliseconds, UTC.

---

## POST /devices/register

First-boot pairing. No auth header required (the device doesn't have a token yet).

**Request** (`DeviceRegisterRequest`):
```json
{ "pairingCode": "ABC-123", "deviceModel": "sdk_google_atv64_arm64", "installationId": "3f2b6c1a-9e2d-4b7a-8f1a-2c9d6e4b7a1f" }
```
`installationId` is a UUID generated and persisted locally on first boot (never a hardware identifier) — it lets the backend correlate repeated registration attempts from the same physical install even before a `DeviceResponse.id` exists.

**Response 200** (`DeviceResponse`):
```json
{
  "id": "demo-device",
  "organizationId": null,
  "name": "Signora Demo Device",
  "status": "REGISTERED",
  "registeredAt": 1755300000000,
  "authToken": "eyJhbGciOi..."
}
```

**Errors**: `400` invalid pairing code, `409` code already used.

---

## GET /devices/me

**Response 200** (`DeviceResponse`, same shape as above, `authToken: null` — tokens are only issued at registration).

**Errors**: `401` invalid/expired token.

---

## POST /devices/heartbeat

Sent periodically (Phase 6, `DeviceHealthManager`) to report liveness and receive pending remote commands.

**Request** (`HeartbeatRequest`):
```json
{ "currentContentId": "content-promo", "appVersion": "1.0" }
```

**Response 200** (`HeartbeatResponse`):
```json
{ "acknowledgedAt": 1755300005000, "pendingCommands": [{ "id": "cmd-1", "type": "SYNC_NOW", "issuedAt": 1755299990000 }] }
```

**Errors**: `401` unauthorized.

---

## GET /content

**Response 200** (paginated `ContentResponse`):
```json
{
  "items": [
    {
      "id": "content-promo",
      "name": "Promo",
      "type": "IMAGE",
      "mediaFileId": "media-promo",
      "durationOverrideMillis": 5000,
      "version": 1,
      "updatedAt": 1755300000000
    }
  ],
  "page": 0, "pageSize": 50, "totalItems": 4
}
```

A companion `GET /content/media` returns the matching `MediaFileResponse` list:
```json
{
  "id": "media-promo",
  "url": "https://cdn.signora.example.com/promo.jpg",
  "version": 1,
  "checksum": "sha256:4f4d0432...",
  "sizeBytes": 800000,
  "mimeType": "image/png",
  "updatedAt": 1755300000000
}
```

---

## GET /playlists

**Response 200** (paginated `PlaylistResponse`):
```json
{
  "items": [
    {
      "id": "playlist-default",
      "name": "Default Playlist",
      "repeat": true,
      "updatedAt": 1755300000000,
      "items": [
        { "id": "item-1", "contentId": "content-welcome", "position": 0, "durationOverrideMillis": null, "enabled": true }
      ]
    }
  ],
  "page": 0, "pageSize": 50, "totalItems": 1
}
```

---

## GET /schedules

**Response 200** (`ScheduleResponse[]`, not paginated):
```json
[
  {
    "id": "schedule-default",
    "name": "All Day",
    "type": "DAILY",
    "startMinuteOfDay": 0,
    "endMinuteOfDay": 1440,
    "playlistId": "playlist-default",
    "daysOfWeekMask": null,
    "enabled": true
  }
]
```
`daysOfWeekMask`: `null` = every day; otherwise a bitmask, Monday = bit 0 … Sunday = bit 6.

---

## GET /sync/manifest

Lightweight version/checksum list — lets a device detect *what changed* before paying the cost of a full `/content` fetch. This is what `SyncEngine` polls first.

**Response 200** (`SyncManifestResponse`):
```json
{
  "serverTimeMillis": 1755300010000,
  "content": [
    { "contentId": "content-promo", "version": 1, "checksum": "sha256:4f4d0432..." },
    { "contentId": "content-menu", "version": 2, "checksum": "sha256:8d5f627c..." }
  ]
}
```

**Versioning**: a content id absent from this list that exists locally means it was removed remotely — the client prunes it. A `version` that differs from the client's locally-stored value means the client should refetch that content item (and re-download its media, since the media file itself may have changed).

---

## POST /devices/commands/ack

Acknowledges a remote command was received/executed. `sync`'s `HeartbeatWorker` calls this after `DeviceCommandHandler` (`core:model`) runs each command returned by a heartbeat's `pendingCommands` — see `docs/ARCHITECTURE.md`'s Phase 7 section for the transport-agnostic dispatch design.

**Request** (`CommandAckRequest`):
```json
{ "commandId": "cmd-1", "success": true, "message": null }
```

**Response 200**: empty body.

---

## Response/DTO summary

| Model | Kotlin type (`core:network.dto`) |
|---|---|
| `DeviceResponse` | `DeviceResponseDto` |
| `ContentResponse` | `ContentDto` (+ `MediaFileDto`) |
| `PlaylistResponse` | `PlaylistDto` (+ `PlaylistItemDto`) |
| `ScheduleResponse` | `ScheduleDto` |
| `SyncManifestResponse` | `SyncManifestDto` (+ `ContentVersionDto`) |
| `HeartbeatResponse` | `HeartbeatResponseDto` |
| `CommandResponse` | `CommandDto` |
| `ApiErrorResponse` | `ApiErrorDto` |
