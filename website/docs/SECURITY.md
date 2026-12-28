# Security Policy and Design

## 1. Security Goals

Minecraft File Analyzer is designed to protect:
- Player accounts
- Minecraft usernames and account information
- Uploaded logs and crash reports
- Administrator access
- Private player data

The backend security systems described here are planned and are not yet implemented.

## 2. Authentication

### Premium Players
- Use official Microsoft sign-in.
- Validate the Minecraft Java profile through trusted Microsoft/Minecraft services.
- Never trust a username supplied by the client alone.

### Cracked Players
- Register using an email address and password.
- Require email verification.
- Mark Minecraft usernames as unverified.
- Do not claim that email verification proves ownership of a Minecraft username.

### Administrators
- Use a separate administrator login.
- Never use a public player registration flow to grant administrator access.
- Require strong authentication and preferably MFA or passkeys.
- Never store an email provider password.

## 3. Password Protection

- Hash passwords using a modern password-hashing algorithm such as Argon2id.
- Never store plaintext passwords.
- Never log passwords, authentication tokens, or session secrets.
- Use secure password-reset procedures.
- Rate-limit login and password-reset attempts.

## 4. Authorization

- Every protected backend request must verify the authenticated account.
- Players may access only their own reports.
- Administrators may access reports only through explicit administrator permissions.
- Never rely on frontend visibility or hidden buttons for security.
- Deny access by default.

## 5. File Upload Restrictions

The planned upload system will accept only approved Minecraft log and crash-report formats.

Allowed formats:
- `.log`
- Approved crash-report `.txt` files

Disallowed formats include:
- `.jar`
- `.exe`
- `.zip`
- Images
- Arbitrary executable or binary files

The backend must validate file content, size, and format. File extensions alone are not sufficient.

## 6. File Privacy

- Store uploaded reports in private storage.
- Associate each report with a permanent internal account ID.
- Never use a Minecraft username as the only security identifier.
- Do not expose private storage paths publicly.
- Use short-lived authorized download links where appropriate.
- Allow players to delete their own uploaded reports.
- Prevent one player from accessing another player's files.

## 7. Upload Consent

The Fabric mod must not upload files silently.

Before uploading:
1. Explain what file will be uploaded.
2. Explain that the report may contain personal information.
3. Ask the player for explicit consent.
4. Upload only the selected report.
5. Clearly report whether the upload succeeded.

## 8. Transport and Infrastructure

- Require HTTPS.
- Protect authentication sessions with secure cookie settings.
- Keep secrets in server-side environment variables.
- Never commit API keys, database passwords, or private tokens to Git.
- Keep dependencies updated.
- Apply rate limits to sensitive endpoints.

## 9. Administrator Protection

- Enforce administrator permissions on the server.
- Log sensitive administrative actions.
- Protect account-management and file-management operations.
- Avoid exposing administrator data through public APIs.
- Review administrator access regularly.

## 10. Security Testing

Before enabling real accounts or uploads, test:
- Unauthorized access attempts
- Cross-account file access
- Invalid file uploads
- Oversized uploads
- Authentication abuse
- Session expiration and revocation
- Administrator privilege escalation
- Password reset security

## 11. Current Status

This document describes planned security requirements. Authentication, backend authorization, secure storage, and upload protections must be implemented and tested before handling real player accounts or private reports.
