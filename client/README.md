# Fieldnotes client

React + Vite frontend for the Blog Management System.

## Run locally

1. Start the Spring Boot backend on `http://localhost:8080`.
2. In this directory, run `npm install`.
3. Run `npm run dev` and open the URL printed by Vite (usually `http://localhost:5173`).

Vite proxies `/api` requests to the backend. The client currently connects to:

- `GET`, `POST`, `DELETE /api/v1/categories`
- `GET`, `POST`, `DELETE /api/v1/tags`

The backend does not currently expose post or user endpoints. The dashboard therefore shows the post API as unavailable instead of storing pretend posts locally. Post creation also needs an author because the backend `Post` entity requires one.

For a different backend port, change the target in `vite.config.js`.
