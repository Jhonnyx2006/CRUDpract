# Frontend

This project was generated using [Angular CLI](https://github.com/angular/angular-cli) version 22.0.8.

## Development server

To start a local development server, run:

```bash
ng serve
```

Once the server is running, open your browser and navigate to `http://localhost:4200/`. The application will automatically reload whenever you modify any of the source files.

## Login

The backend authenticates accounts from the `usuarios` table using their email,
BCrypt password hash, and `ADMIN` or `VENDEDOR` role. Before starting Spring Boot,
set `JWT_SECRET` to a random value of at least 32 characters. For local
development on macOS, generate one with:

```bash
export JWT_SECRET="$(openssl rand -hex 32)"
```

Keep the secret outside the repository. The frontend stores the access token for
the current browser session and sends it with protected API requests.

Administrators can create and modify accounts from the **Usuarios** section.
New passwords are stored as BCrypt hashes; when modifying an existing account,
leave the password field empty to keep its current password. The backend
restricts `/api/usuarios` to accounts with the `ADMIN` role.

## Code scaffolding

Angular CLI includes powerful code scaffolding tools. To generate a new component, run:

```bash
ng generate component component-name
```

For a complete list of available schematics (such as `components`, `directives`, or `pipes`), run:

```bash
ng generate --help
```

## Building

To build the project run:

```bash
ng build
```

This will compile your project and store the build artifacts in the `dist/` directory. By default, the production build optimizes your application for performance and speed.

## Running unit tests

To execute unit tests with the [Vitest](https://vitest.dev/) test runner, use the following command:

```bash
ng test
```

## Running end-to-end tests

For end-to-end (e2e) testing, run:

```bash
ng e2e
```

Angular CLI does not come with an end-to-end testing framework by default. You can choose one that suits your needs.

## Additional Resources

For more information on using the Angular CLI, including detailed command references, visit the [Angular CLI Overview and Command Reference](https://angular.dev/tools/cli) page.
