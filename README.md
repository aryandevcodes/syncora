# Syncora

**A full-stack team collaboration platform unifying real-time chat, voice/video calls, collaborative whiteboarding, notes, tasks, contacts, email, and subscriptions — engineered with Java 21, Spring Boot 3.5.7, PostgreSQL, and React 18.**

[![CI](https://github.com/aryandevcodes/syncora/actions/workflows/ci.yml/badge.svg)](https://github.com/aryandevcodes/syncora/actions/workflows/ci.yml)
[![License: MIT](https://img.shields.io/badge/License-MIT-blue.svg)](LICENSE)
![Java 21](https://img.shields.io/badge/Java-21-007396?logo=openjdk&logoColor=white)
![Spring Boot 3.5.7](https://img.shields.io/badge/Spring%20Boot-3.5.7-6DB33F?logo=springboot&logoColor=white)
![PostgreSQL](https://img.shields.io/badge/PostgreSQL-316192?logo=postgresql&logoColor=white)
![React 18](https://img.shields.io/badge/React-18.3-61DAFB?logo=react&logoColor=061B2B)
![TypeScript 5.8](https://img.shields.io/badge/TypeScript-5.8-3178C6?logo=typescript&logoColor=white)

<p align="center">
  <img src="https://github.com/user-attachments/assets/15a80cd2-35d3-4b96-9faf-f08154361fea" alt="Syncora Platform Overview" width="880" />
</p>

---

## Why Syncora

Teams often split communication and day-to-day execution across separate apps. **Syncora** brings synchronous collaboration (messaging, voice/video, whiteboarding) and structured workspace tools (tasks, notes, contacts, email, subscriptions) behind a single modular Spring Boot backend and a responsive React + TypeScript SPA.

---

## Architecture

```mermaid
flowchart LR
    UI["React 18 + TypeScript (Vite)<br/>Tailwind CSS · Radix UI"] -->|REST + JWT| API["Spring Boot 3.5.7 API<br/>Java 21 · Spring Security · OAuth2"]
    UI -->|STOMP / SockJS| WS["Spring WebSocket<br/>Subscription Updates"]
    UI <-->|Messaging & Voice Signaling| ABLY["Ably Realtime"]
    UI <-->|Video Conferencing| ZEGO["ZegoCloud SDK"]
    API -->|Spring Data JPA| DB[("PostgreSQL")]
    API -->|Token Issuance| ABLY
```

---

## Core Modules & Backend Map

All backend domains live under `src/main/java/com/syncora/`:

| Module | Controllers | Capabilities |
| :--- | :--- | :--- |
| **Auth & Security** | `AuthController` | Stateless JWT auth (`jjwt 0.13.0`), Spring Security, OAuth2 client support |
| **Users** | `UserController` | Profile management and account endpoints |
| **Chat & Files** | `ChatController`, `ChatFileController` | Real-time messaging, sender-restricted message deletion, file sharing |
| **Realtime Signaling** | `AblyController` | Server-side Ably token generation (`ably-java`) for chat and voice calls |
| **Video Calls** | `VideoCallHistoryController` | Call history tracking paired with ZegoCloud video conferencing |
| **Whiteboard** | Frontend (`Excalidraw` / `white-web-sdk`) | Collaborative drawing and ideation canvas |
| **Notes & Tasks** | `NoteController`, `TaskController` | Rich-text notes (`react-quill`) and drag-and-drop task workflows (`@dnd-kit`) |
| **Contacts** | `ContactController` | Team directory and contact management |
| **Email** | `EmailController` | Database-backed email module |
| **Subscriptions** | `SubscriptionController`, `SubscriptionWebSocketController` | Plan management with real-time WebSocket updates |
| **API Docs** | `SwaggerController` | OpenAPI 3 / Swagger UI via `springdoc-openapi 2.8.13` |

---

## Tech Stack

**Backend**
* **Java 21** · **Spring Boot 3.5.7** · Maven Wrapper (`mvnw` / `mvnw.cmd`)
* **Spring Security**, **OAuth2 Client**, **JJWT (`0.13.0`)**
* **Spring Data JPA** + **PostgreSQL**
* **Spring WebSocket** (STOMP/SockJS), **Spring Retry (`2.0.5`)**
* **Ably Java SDK (`1.2.10`)**, **Springdoc OpenAPI (`2.8.13`)**, Jakarta Validation, Lombok

**Frontend (`syncora_frontend/`)**
* **React 18.3**, **TypeScript 5.8**, **Vite 5.4**, **Tailwind CSS 3.4**
* **Radix UI / shadcn/ui**, **TanStack Query**, **React Router 6**, **React Hook Form + Zod**, **Axios**
* **Ably JS (`2.14`)**, **ZegoCloud UIKit / Express WebRTC**, **`@stomp/stompjs` + `sockjs-client`**
* **Excalidraw (`0.18`)**, **`white-web-sdk`**, **`react-quill`**, **`@dnd-kit`**, **Recharts / Chart.js**, **Framer Motion**, **jsPDF**

**Infrastructure & CI/CD**
* **Docker** (`Dockerfile` at repo root)
* **GitHub Actions** (`.github/workflows/`): `ci.yml`, `backend-deploy.yml`, `frontend-deploy.yml`, `service-scale.yml`

---

## Screenshots

<table>
  <tr>
    <td align="center"><img src="img/login.png" alt="Login" width="420" /><br/><sub><b>Login</b></sub></td>
    <td align="center"><img src="img/signup.png" alt="Signup" width="420" /><br/><sub><b>Sign Up</b></sub></td>
  </tr>
  <tr>
    <td align="center"><img src="img/chat.png" alt="Real-time Chat" width="420" /><br/><sub><b>Real-time Chat</b></sub></td>
    <td align="center"><img src="img/videoCall.png" alt="Video Call" width="420" /><br/><sub><b>Video Conferencing</b></sub></td>
  </tr>
  <tr>
    <td align="center"><img src="img/draw.png" alt="Whiteboard" width="420" /><br/><sub><b>Collaborative Whiteboard</b></sub></td>
    <td align="center"><img src="img/email.png" alt="Email Module" width="420" /><br/><sub><b>Email Module</b></sub></td>
  </tr>
</table>

---

## Repository Structure

```text
syncora/
├── .github/workflows/          # CI build + backend/frontend deploy & scaling workflows
├── Dockerfile                  # Backend container build
├── img/                        # Application screenshots
├── pom.xml                     # Spring Boot 3.5.7 / Java 21 Maven config
├── mvnw / mvnw.cmd             # Maven Wrapper
├── src/
│   ├── main/
│   │   ├── java/com/syncora/   # Modular REST, WebSocket, and security packages
│   │   └── resources/          # Config templates (application1.properties) & static assets
│   └── test/java/com/syncora/  # Backend tests
└── syncora_frontend/           # React 18 + Vite + TypeScript SPA
    ├── package.json
    └── src/
```

---

## Getting Started

### Prerequisites
* **JDK 21**
* **Node.js 18+** & **npm**
* **PostgreSQL 16** (local or via Docker)
* **Ably** and **ZegoCloud** credentials (for real-time chat/voice and video features)

### 1. Start PostgreSQL (Docker)

```bash
docker run --name syncora-postgres \
  -e POSTGRES_USER=syncora \
  -e POSTGRES_PASSWORD=secret \
  -e POSTGRES_DB=syncora \
  -p 5432:5432 -d postgres:16
```

### 2. Configure & Run the Backend

Copy `src/main/resources/application1.properties` to `src/main/resources/application-local.properties` (kept untracked) and set your database URL, JWT secret, OAuth2, and Ably credentials.

```bash
# macOS / Linux
./mvnw spring-boot:run -Dspring-boot.run.profiles=local

# Windows (PowerShell)
.\mvnw.cmd spring-boot:run -Dspring-boot.run.profiles=local
```

* API base URL: `http://localhost:8080`
* Swagger UI: `http://localhost:8080/swagger-ui.html`

### 3. Run the Frontend

```bash
cd syncora_frontend
npm install
npm run dev
```

* App URL: `http://localhost:5173`

### 4. Production Builds

```bash
# Backend
./mvnw -B package -DskipTests
java -jar target/SYNCORA-0.0.1-SNAPSHOT.jar

# Frontend
cd syncora_frontend && npm run build
```

---

## Security Practices

* Secrets, API keys, and HTTPS keystores are **never committed** — inject all credentials via environment variables or untracked local property files.
* Endpoints are protected with stateless **JWT authentication** (`jjwt`) and ownership checks (e.g., only the message sender can delete their own message).
* Rotate third-party SDK keys (Ably, ZegoCloud) and enforce HTTPS / WSS in production deployments.

---

## Contributing

1. Fork the repo and create a feature branch (`git checkout -b feat/your-feature`).
2. Follow [Conventional Commits](https://www.conventionalcommits.org/) (`feat:`, `fix:`, `docs:`, `ci:`).
3. Ensure `mvn -B test-compile` and `npm run build` succeed before opening a pull request.

---

## License

Licensed under the [MIT License](LICENSE).