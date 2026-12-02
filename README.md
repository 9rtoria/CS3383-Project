# Drift — A Full-Stack Kanban Task Planning Web Application

**CS3383 Group 3 Project**

A browser-based Kanban task planning application built with **Java 17 + Spring Boot 3.5 + SQLite + vanilla HTML/CSS/JavaScript**. Enables individuals and teams to organize tasks across configurable boards, visualise daily workloads, schedule focus sessions, and receive intelligent auto-planning recommendations.

---

## Requirements

- **JDK 17 or newer** — check with `java -version`. Required both to run the release JAR and to build from source.
- **No Maven installation required** — building or running from source uses the bundled Maven Wrapper (`mvnw.cmd` on Windows, `./mvnw` on macOS/Linux). Running the prebuilt JAR does not use Maven at all.
- No database server needed — SQLite is embedded, and the `data/` folder is created automatically on first run.
- An internet connection is needed only on the first build, so the Maven Wrapper can download dependencies.

---

## Quick Start

### Option 1 — Run the prebuilt JAR (no Maven, no source needed)

Requires Java 17 or newer. The JAR is self-contained: Spring Boot, Tomcat, and every dependency are bundled inside it.

```powershell
cd path\to\release
$env:SEED_DEMO="true"
java -jar project3383.jar
```

> The Maven Wrapper (`mvnw.cmd`) only exists in the source project root, next to `pom.xml`. It is **not** shipped in the release folder or in `target\`, so `.\mvnw.cmd` will fail there. Use `java -jar` instead.

Then open **http://localhost:3383** and sign in with:

```
Email:    demo@drift.local
Password: DriftDemo123!
```

`SEED_DEMO=true` seeds the demo workspace on an empty database. It does not overwrite an existing database.

### Option 2 — Run from source (development)

Run from the project root, where `mvnw.cmd` and `pom.xml` live — not from `target\`.

Windows PowerShell:

```powershell
$env:SEED_DEMO="true"
.\mvnw.cmd spring-boot:run
```

macOS / Linux:

```bash
SEED_DEMO=true ./mvnw spring-boot:run
```

### Run without demo data

From the release folder:

```powershell
java -jar project3383.jar
```

Or from the source project root:

```powershell
.\mvnw.cmd spring-boot:run
```

Then open **http://localhost:3383/auth** to create a guest workspace, register, or sign in.

The `data/` folder is created automatically on first run; `project3383.db` and `attachments/` are populated immediately, and `mfa.key` appears when MFA is first used. Back up the folder before deleting it — see [Reset Local Data](#reset-local-data).

---

## Build the JAR

Run from the project root, where `pom.xml` and the Maven Wrapper live:

```powershell
.\mvnw.cmd -DskipTests package
```

The artifact is written to `target\project3383-0.0.1-SNAPSHOT.jar`. `target\` holds only build output and does **not** contain `mvnw.cmd`, so always build from the project root.

Run the built JAR:

```powershell
java -jar target\project3383-0.0.1-SNAPSHOT.jar
```

To seed demo data when running the JAR:

```powershell
$env:SEED_DEMO="true"
java -jar target\project3383-0.0.1-SNAPSHOT.jar
```

To use a different port:

```powershell
java -jar target\project3383-0.0.1-SNAPSHOT.jar --server.port=3390
```

---

## Run Tests

Run from the project root:

```powershell
.\mvnw.cmd test
```

Results: **68 tests, 0 failures, 0 errors, 0 skipped** (verified 2026-11-30).

To run a specific test class:

```powershell
.\mvnw.cmd test -Dtest=ApiSmokeTest
.\mvnw.cmd test -Dtest=MfaGuardTest
```

To generate a JaCoCo coverage report:

```powershell
.\mvnw.cmd test jacoco:report
# Report at: target/site/jacoco/index.html
```

---

## Reset Local Data

Stop the application, then delete:

```
data/project3383.db
data/attachments/*
data/mfa.key
```

The `data/` folder is created in the working directory you launch from — the folder containing the JAR for a release, or the project root when running from source. The next launch recreates these files automatically. This is destructive — back up first if the data matters.

---

## Project Structure

| Directory | Purpose |
|---|---|
| `src/main/java/com/project3383/api/` | REST controllers (27) and DTOs (44 record types) |
| `src/main/java/com/project3383/app/` | Service layer: business logic, auto-plan algorithm, security, scheduling |
| `src/main/java/com/project3383/auth/` | Authentication interceptor and user-identity resolution |
| `src/main/java/com/project3383/config/` | Spring configuration (security, web, CORS) |
| `src/main/resources/db/migration/` | Flyway versioned migrations (V1–V13) |
| `src/main/resources/static/` | Frontend: HTML, CSS, vanilla JS, service worker, i18n, PWA manifest |
| `src/test/` | 8 test classes, 68 test invocations |
| `docs/` | PARITY.md, ACCEPTANCE.md, screenshots, sequence diagrams, class/use-case diagrams |
| `scripts/` | Cross-application parity audit (Playwright) |

---

## Key Documentation

- **`docs/PARITY.md`** — Complete Phase 0 parity matrix: 64 API paths, 37 data models, all UI behaviour surfaces verified as DONE
- **`docs/ACCEPTANCE.md`** — Final acceptance report: build, test, browser, accessibility, performance, and security verification
- **`docs/sequence diagram/`** — 24 sequence diagrams covering all major runtime interactions
- **`Group_3_Project_Report.docx`** — Full project report (§1–§7, appendices)
- **`src/main/resources/openapi.yaml`** — OpenAPI 3.0.3 specification

---

## Tech Stack

| Component | Choice |
|---|---|
| Language | Java 17 |
| Framework | Spring Boot 3.5.3 |
| Database | SQLite 3.45 (embedded, via sqlite-jdbc) |
| Migrations | Flyway 10 (13 versioned migrations) |
| Build | Maven Wrapper 3.9 |
| Frontend | Plain HTML/CSS/vanilla JS — no React, no Tailwind, no build step |
| Testing | JUnit 5, Mockito, MockMvc, Hamcrest, JaCoCo 0.8.13 |
| Acceptance | Playwright (cross-browser), axe-core (accessibility), Lighthouse (performance) |

---

## Feature Summary

- **Auth:** guest sessions, email/password sign-up/sign-in, magic-link sign-in, OAuth (GitHub/Google/Apple), OIDC SSO, TOTP MFA with encrypted secrets and backup codes
- **Workspaces:** personal/team/org workspaces, members, roles (OWNER/ADMIN/MEMBER/GUEST), invitations, versioned policies
- **Boards:** 4 templates, create/duplicate/archive/delete, private visibility, WIP limits, public read-only share links, column reordering
- **Tasks:** full CRUD, drag-to-move, assignee, recurrence, due dates/times, estimates, priorities, labels, dependencies, comments, checklists, attachments (10 MB limit), activity feed, version-based optimistic concurrency
- **Planning:** Today view with capacity tracking, Day Flow 24-hour rail, deterministic Auto-plan (greedy interval scheduling), Focus Mode timer, Quick Capture with voice input
- **Views:** Board (card/list), Calendar (month + ICS), Search (tokenized, filtered), Insights (timeline/workload), Upcoming, Archive
- **Enterprise:** API tokens (bearer auth), admin audit log, webhooks (HMAC-signed Slack/Teams/generic), automations (trigger/condition/action with preview), import/export (JSON/CSV)
- **Quality:** English + Traditional Chinese (771 keys), offline/PWA with write queuing, WCAG 2.1 AA accessibility (0 axe-core violations), responsive (390px–1440px), Sound Lab, keyboard shortcuts, command palette, idempotency keys, undo system

---

## Known Limitations (Documented)

1. Live OAuth/SMTP/OIDC providers require real credentials for final verification; exchange contracts are covered by local mock-provider tests including signature rejection
2. Sub-pixel rendering may differ from the React/Tailwind reference due to different rendering engines
3. Offset cursors in search pagination can shift under concurrent edits
4. Webhook secret rotation requires re-entering secrets
5. A dedicated label-manager screen is not present; label APIs, assignment, and task-scoped labels are fully implemented

---

## Production Deployment

Run with the `prod` profile for production settings:

```powershell
$env:SPRING_PROFILES_ACTIVE='prod'
java -jar target\project3383-0.0.1-SNAPSHOT.jar
```

The `prod` profile enables `Secure` cookies, forwarded-header handling, HSTS, compression, static caching, and disables the magic-link development URL preview. TLS termination should be handled by a reverse proxy.

Provider credentials are read from environment variables: `GITHUB_CLIENT_ID`, `GITHUB_CLIENT_SECRET`, `GOOGLE_CLIENT_ID`, `GOOGLE_CLIENT_SECRET`, `APPLE_CLIENT_ID`, `APPLE_CLIENT_SECRET`. SMTP uses the standard `SPRING_MAIL_*` variables.

---

*Group 3 — Lee Kwan Ho, Leung King Fai, Yip Tung Yin, Chan Chun Hin, Yiu Ching Lam*