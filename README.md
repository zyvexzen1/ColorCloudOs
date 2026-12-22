# ColorCloud OS

**Cloud-first Android client**  
Package: `com.colorcloud.os`  
Repository: https://github.com/zyvexzen1/ColorCloudOs

ColorCloud OS is designed as a single Android application for managing hosted Android / Cloud Phone sessions. The product direction is cloud-only; it does not bundle a local Android virtual machine.

## Roles

- **Free:** dashboard and free account features; no Cloud Phone session access.
- **Reseller:** limited customer and session management granted by backend permissions.
- **Admin:** operational controls and role management, after server-side verification.

The Android client is never the authority for role assignment. Every protected operation must be checked by the backend.

## Android client screens

The current source includes navigable screens for:
- Cloud Phone
- Account and license
- Device Manager
- File Manager
- Backup and Recovery
- Network Center
- Multi-Instance
- Plugin Center
- Developer Center
- Admin Control
- Settings

These are client-side UI foundations. Buttons for server-dependent operations remain disabled until their APIs and infrastructure exist.

## Not yet connected

- Authentication and secure token lifecycle
- Backend role, license, quota, and permission enforcement
- Android VM provisioning and lifecycle management
- Remote display streaming and touch/input forwarding
- File transfer and object storage
- Backup snapshots and restore
- Network diagnostics from real sessions
- Multi-instance scheduling
- Plugin signing and distribution
- Admin/reseller operational APIs

## Required infrastructure

A database by itself does not run Android virtual devices. A production deployment needs:
1. Android-capable virtualization hosts or a managed Cloud Phone provider.
2. An authenticated HTTPS backend for users, roles, subscriptions, quotas, and session lifecycle.
3. Secure remote display and input transport.
4. Object storage for user files and backup snapshots.
5. Monitoring, audit logs, resource quotas, and abuse prevention.

## Proposed API contract

These are design routes only; no live server is configured:
- `POST /v1/auth/session`
- `GET /v1/me`
- `GET /v1/cloud/instances`
- `POST /v1/cloud/instances`
- `POST /v1/cloud/instances/{id}/start`
- `POST /v1/cloud/instances/{id}/stop`
- `GET /v1/cloud/instances/{id}/connection`
- `GET /v1/admin/users`
- `PATCH /v1/admin/users/{id}/role`

## Build

GitHub Actions is configured to build a debug APK using Gradle and upload it as the `ColorCloudOS-debug` artifact. A successful workflow run is required before sharing an APK. Debug builds are for testing, not production distribution.
