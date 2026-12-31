# micronaut-plus-react
Micronaut 5, Vite, React and Vitest.

## Run the app

From the repository root:

```sh
./gradlew -p backend run
```

This builds the frontend and serves it from the backend at `http://localhost:8080`.

## Run the frontend dev server

Use Node.js 26.15.1 and npm 11.21.3. Start the backend in one terminal:

```sh
./gradlew -p backend run
```

Then start Vite in a second terminal:

```sh
cd frontend
npm ci
npm run dev
```

Open `http://localhost:8081`. Vite proxies `/api` requests to the backend on port 8080.
