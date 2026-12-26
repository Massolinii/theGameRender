# The Game Render

A gallery for exploring game art generated with Midjourney. Browse environments, characters and props by collection, search the text of a prompt and save favourite images to your account.

I built this as my final project at EPICODE in 2023. The React frontend talks to a Spring Boot API. PostgreSQL stores the catalogue and user accounts, and Cloudinary handles image uploads.

## Run locally

The original stack uses Create React App and Spring Boot 3.1. Some dependencies are deprecated. Review them before deploying the application.

### 1. Prepare the database and API

Use Java 17 and a fresh PostgreSQL database called `game_render`. Hibernate updates the schema on startup and the application seeds sample content.

Set these environment variables in the terminal that will run the backend.

| Variable | Value |
|---|---|
| `DB_URL` | Defaults to `jdbc:postgresql://localhost:5432/game_render` |
| `DB_USERNAME` | Defaults to `postgres` |
| `DB_PASSWORD` | Password for the PostgreSQL user |
| `JWT_SECRET` | Base64-encoded signing key |
| `CLOUDINARY_CLOUD_NAME` | Cloudinary cloud name |
| `CLOUDINARY_API_KEY` | Cloudinary API key |
| `CLOUDINARY_API_SECRET` | Cloudinary API secret |

Demo accounts are optional. To create one, set all three variables for that account before starting the API.

| Role | Username | Email | Password |
|---|---|---|---|
| Admin | `DEMO_ADMIN_USERNAME` | `DEMO_ADMIN_EMAIL` | `DEMO_ADMIN_PASSWORD` |
| User | `DEMO_USER_USERNAME` | `DEMO_USER_EMAIL` | `DEMO_USER_PASSWORD` |

If an account already exists with the supplied email address, the startup routine leaves it unchanged.

### 2. Start the backend

In `game_render_backend`, run `sh mvnw spring-boot:run` on macOS or Linux, or `.\mvnw.cmd spring-boot:run` in Windows PowerShell. The API listens on port 8080.

### 3. Start the gallery

In a second terminal, open `game_render_frontend` and run the following commands with Node.js 24.

```sh
npm ci
npm start
```

Open [localhost:3000](http://localhost:3000). To explore the API directly, import the [Postman collection](API_docs/Game%20Render.postman_collection.json), set its variables locally and choose your own files for upload requests.

## Tests and builds

| Directory | Command | Coverage |
|---|---|---|
| `game_render_frontend` | `npm test -- --watchAll=false --runInBand` | Search terms containing URL delimiters and failed requests |
| `game_render_frontend` | `npm run build` | Production frontend build |
| `game_render_backend` | `sh mvnw verify` or `.\mvnw.cmd verify` | API build and collection service tests for duplicate names, category lookup and missing collections |

The [frontend tests](game_render_frontend/src/api.test.js) mock network requests. The [service tests](game_render_backend/src/test/java/com/gamerender/CollectionServiceTest.java) use mocked dependencies. To check persistence, run both services, register an account, save an image to favourites and reload the page.

## AI disclosure

I used AI tools during development to help with code, tests and documentation.

## Licence

The Game Render is released under the [MIT Licence](https://opensource.org/licenses/MIT).
