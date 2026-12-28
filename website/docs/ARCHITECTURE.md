# System Architecture

## 1. Overview

Minecraft File Analyzer consists of two main parts:

- A Minecraft Fabric mod that analyzes local Minecraft logs and crash reports.
- A companion website that will provide player accounts, report management, and administrator tools.

The public website is deployed. The backend and account systems are planned future components.

## 2. Planned System Components

### Frontend
- Next.js
- React
- TypeScript
- Tailwind CSS
- Player dashboard
- Administrator dashboard

### Backend API
The backend will handle:
- Authentication and authorization
- Player account management
- Log and crash-report uploads
- File ownership checks
- Administrator operations
- Communication with the Fabric mod

### Database
A planned PostgreSQL database will store:
- Internal player IDs
- Account information
- Minecraft usernames
- Authentication provider information
- File metadata
- Upload timestamps
- Account roles and permissions

Passwords must never be stored as plaintext.

### File Storage
Uploaded reports will use private storage rather than public website directories.

Each player's files will be associated with a permanent internal account ID. Minecraft usernames will be display labels, not storage security identifiers.

## 3. Account Types

### Premium Minecraft Players
Players will be able to authenticate using Microsoft sign-in.

The backend must validate the Minecraft Java profile and ownership rather than trusting a Microsoft login alone.

### Cracked Minecraft Players
Players will be able to register using:
- Email address
- Password
- Email verification
- A chosen Minecraft username

These usernames will be marked as unverified because there is no authoritative ownership verification for cracked accounts.

### Administrator
The administrator will use a separate protected account.

Administrator permissions must be checked by the backend on every privileged request.

Hiding administrator pages in the frontend is not sufficient security.

## 4. Planned Communication Flow

1. A player opens Minecraft.
2. The Fabric mod analyzes local logs and crash reports.
3. The player explicitly chooses whether to upload a report.
4. The mod authenticates with the backend.
5. The backend validates the account and upload permissions.
6. The backend validates the file type and size.
7. The report is stored privately.
8. The database records its owner and metadata.
9. The player can view their own reports on the website.
10. An authorized administrator can inspect reports for troubleshooting.

## 5. Security Boundaries

- The frontend is not trusted to enforce permissions.
- The backend validates every request.
- Players cannot access another player's reports.
- Administrator access requires server-side authorization.
- Uploads are restricted to approved Minecraft log and crash-report formats.
- Files are stored outside publicly accessible directories.

## 6. Future Development Order

1. Design the backend API.
2. Create the database schema.
3. Implement authentication.
4. Implement secure file uploads.
5. Build the player dashboard.
6. Build the administrator dashboard.
7. Integrate the Fabric mod with the backend.
8. Perform security and integration testing.

## 7. Current Implementation Status

| Component | Status |
|---|---|
| Public website | Implemented |
| Fabric log analysis | Implemented in mod |
| Fabric mod menu and screens | Implemented in mod |
| Backend API | Planned |
| Database | Planned |
| Player authentication | Planned |
| File uploads | Planned |
| Player dashboard | Planned |
| Administrator dashboard | Planned |
