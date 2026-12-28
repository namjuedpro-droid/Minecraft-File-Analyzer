# Minecraft File Analyzer — Deployment Guide

## 1. Overview

The website is deployed using Vercel and connected to GitHub.

It is built with Next.js.

**Important:** The public website is deployed. Backend, authentication, database, and file uploads are not implemented yet.

## 2. Current Deployment Configuration

- Hosting: Vercel
- Repository: Minecraft-File-Analyzer
- Production branch: `main`
- Root directory: `website`
- Framework: Next.js
- Build command: `npm run build`
- Install command: `npm install`

Vercel should automatically deploy new commits pushed to the connected production branch.

## 3. Deploying Through Vercel

1. Sign in to Vercel.
2. Open the Minecraft File Analyzer project.
3. Confirm the correct GitHub repository is connected.
4. Open project settings.
5. Confirm the root directory is `website`.
6. Confirm the framework preset is Next.js.
7. Deploy the project.

After deployment, visit the production URL and check that the homepage loads.

## 4. Local Development

Requirements:
- Node.js
- npm
- Git

Clone the repository:

```bash
git clone https://github.com/namjuedpro-droid/Minecraft-File-Analyzer.git
cd Minecraft-File-Analyzer/website


## 5. Production Build

Before deploying, test the production build:

```bash
npm run build
