# Minecraft File Analyzer — Website

The official companion website for the Minecraft File Analyzer Fabric mod.

Minecraft File Analyzer helps players understand Minecraft logs, identify crashes, and manage mod-related information.

## Project Status

The public landing page is deployed.

The following systems are planned and are NOT implemented yet:
- Player registration and login
- Microsoft authentication for Minecraft Java players
- Email and password registration for cracked players
- Secure log and crash-report uploads
- Player dashboards
- Administrator dashboard
- Backend API and database

## Project Structure

```text
website/
├── docs/
│   ├── API.md
│   ├── ARCHITECTURE.md
│   ├── DEPLOYMENT.md
│   └── SECURITY.md
├── public/
├── src/
│   └── app/
│       ├── globals.css
│       ├── layout.tsx
│       └── page.tsx
├── package.json
└── README.md
