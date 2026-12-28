# Minecraft File Analyzer — API Documentation

## 1. Overview

This document describes the planned API for communication between the Minecraft File Analyzer Fabric mod, website, and backend.

**Important:** This API is a design document. The backend and these endpoints have not been implemented yet.

## 2. API Base Path

Planned base path:

`/api/v1`

All production API communication must use HTTPS.

## 3. Authentication

The planned API will support:

- Microsoft authentication for premium Minecraft Java players.
- Email and password authentication for cracked players.
- Separate administrator authentication.

Protected endpoints will require a valid server-managed session or authorization token.

The Fabric mod must never contain administrator credentials, database credentials, or permanent private API secrets.

## 4. Planned Authentication Endpoints

| Method | Endpoint | Purpose |
|---|---|---|
| POST | `/auth/microsoft/start` | Begin Microsoft sign-in |
| GET | `/auth/microsoft/callback` | Complete Microsoft sign-in |
| POST | `/auth/register` | Register an email/password account |
| POST | `/auth/verify-email` | Verify an email address |
| POST | `/auth/login` | Sign in with email and password |
| POST | `/auth/logout` | End the current session |
| GET | `/me` | Get the current account information |

Microsoft authentication must validate the player's Minecraft Java profile.

Email verification does not prove ownership of a cracked Minecraft username. Such usernames must remain marked as unverified.

## 5. Planned Report Endpoints

| Method | Endpoint | Purpose |
|---|---|---|
| POST | `/uploads` | Upload a report after explicit consent |
| GET | `/reports` | List reports belonging to the current player |
| GET | `/reports/{reportId}` | View report metadata |
| DELETE | `/reports/{reportId}` | Delete an owned report |

Every report request must enforce account ownership on the backend.

## 6. Planned Administrator Endpoints

Administrator routes will be protected by server-side administrator permissions.

| Method | Endpoint | Purpose |
|---|---|---|
| GET | `/admin/players` | List registered players |
| GET | `/admin/players/{playerId}` | View a player's account information |
| GET | `/admin/players/{playerId}/reports` | View a player's uploaded reports |
| GET | `/admin/reports` | Search all uploaded reports |
| DELETE | `/admin/reports/{reportId}` | Delete a report as an administrator |
| PATCH | `/admin/players/{playerId}` | Manage permitted account settings |

Only authorized administrators may use these endpoints. Hiding administrator pages in the frontend is not sufficient protection.

## 7. Upload Requirements

The upload endpoint will:

- Accept `.log` files and approved crash-report `.txt` files only.
- Enforce file-size limits.
- Validate file content and format.
- Require explicit player consent.
- Store files privately.
- Associate each report with a permanent internal account ID.
- Reject executable files, JARs, ZIP archives, images, and unsupported formats.

## 8. HTTP Status Codes

The API should use standard HTTP status codes:

| Code | Meaning |
|---|---|
| 200 | Request successful |
| 201 | Resource created |
| 204 | Request successful, no response body |
| 400 | Invalid request |
| 401 | Authentication required or invalid |
| 403 | Permission denied |
| 404 | Resource not found |
| 409 | Resource conflict |
| 413 | Upload too large |
| 415 | Unsupported file format |
| 429 | Too many requests |
| 500 | Internal server error |

## 9. Error Responses

Errors should return a consistent JSON structure.

Example:

```json
{
  "error": {
    "code": "UNAUTHORIZED",
    "message": "Authentication is required."
  }
}

