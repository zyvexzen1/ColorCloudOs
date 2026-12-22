# ColorCloud OS

**Cloud-first Android companion app** — package: `com.colorcloud.os`

ColorCloud OS is being designed as one Android app for managing hosted Android/Cloud Phone sessions. It does not embed a local virtual Android engine.

## Product roles

- **Free:** account dashboard and free service information; no Cloud Phone session access.
- **Reseller:** limited customer/session management and Cloud Phone access granted by the backend.
- **Admin:** full service administration, role management, server and operational controls.

Role changes must be authorized and enforced by the backend. The Android client must never be the authority for assigning roles or granting paid access.

## Current Android app status

The current app contains an early dark dashboard prototype. It intentionally shows Cloud Phone as unavailable until a real backend and server are configured.

Not yet implemented:
- Sign-in and secure session handling
- Server-side role and license verification
- Android Cloud Phone host/VM provisioning
- Remote display streaming and input forwarding
- File transfer, backup, recovery and multi-instance APIs
- Admin and reseller operational screens

## Required cloud infrastructure

A separate service is required to run Android instances. A database or Supabase project alone does not run Android VMs. The production system needs:
1. An Android-capable virtualization host or managed Cloud Phone provider.
2. An authenticated backend API for users, roles, subscriptions and session lifecycle.
3. Secure remote display/input transport.
4. Object storage for permitted backups and user files.
5. Monitoring, quotas, audit logs and abuse prevention.

## Suggested backend contract

The Android client should eventually call authenticated HTTPS endpoints such as:
- `POST /v1/auth/session`
- `GET /v1/me`
- `GET /v1/cloud/instances`
- `POST /v1/cloud/instances`
- `POST /v1/cloud/instances/{id}/start`
- `POST /v1/cloud/instances/{id}/stop`
- `GET /v1/cloud/instances/{id}/connection`

These are proposed API routes, not live endpoints. The backend must verify every request and enforce role permissions.

## Build

The GitHub Actions workflow builds a debug APK with Gradle. A successful workflow run is required before distributing an APK. Debug APKs are for testing, not production release.
