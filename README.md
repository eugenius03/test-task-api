# Authentication and Processing API

## Technologies Used

  * **Java 21**
  * **Spring Boot**
  * **JWT**
  * **Maven**
  * **PostgreSQL**
  * **Flyway**
  * **Lombok**

-----

### Running the Application

1.  Build the project using Maven & start the application using Docker Compose

    ```sh
    mvn -f auth-api/pom.xml clean package -DskipTests
    mvn -f data-api/pom.xml clean package -DskipTests
    docker compose up -d --build
    ```

    The Flyway migrations will run automatically when the `auth-api` service starts, applying the necessary database schema changes.

2.  The `auth-api` service will be available at `http://localhost:8080`, and the `data-api` service at `http://localhost:8081`.

-----

## API Endpoints

### 1\. Register a New User

Creates a new user account.

**Endpoint**: `POST /api/auth/register`

**Headers**:

  * `Content-Type: application/json`

**Body**:

```json
{
  "email": "test@mail.com",
  "password": "password"
}
```

**cURL Example (Linux/macOS)**:

```sh
curl -X POST http://localhost:8080/api/auth/register \
-H "Content-Type: application/json" \
-d '{"email": "test@mail.com", "password": "password"}'
```

**cURL Example (Windows)**:

```cmd
curl -X POST http://localhost:8080/api/auth/register ^
-H "Content-Type: application/json" ^
-d "{\"email\": \"test@mail.com\", \"password\": \"password\"}"
```

-----

### 2\. Authenticate User and Get a JWT Token

Logs in a user and returns a JWT token for use in subsequent requests.

**Endpoint**: `POST /api/auth/login`

**Headers**:

  * `Content-Type: application/json`

**Body**:

```json
{
  "email": "test@mail.com",
  "password": "password"
}
```

**cURL Example (Linux/macOS)**:

```sh
curl -X POST http://localhost:8080/api/auth/login \
-H "Content-Type: application/json" \
-d '{"email": "test@mail.com", "password": "password"}'
```

**cURL Example (Windows)**:

```cmd
curl -X POST http://localhost:8080/api/auth/login ^
-H "Content-Type: application/json" ^
-d "{\"email\": \"test@mail.com\", \"password\": \"password\"}"
```

-----

### 3\. Process

Sends a text message for processing. This endpoint validates the user's JWT token and then forwards the message to the internal `data-api` service. The processed message is saved as a log entry and returned to the user.

**Endpoint**: `POST /api/process`

**Headers**:

  * `Content-Type: application/json`
  * `Authorization: Bearer <your-jwt-token>`

**Body**:

```json
{
  "text": "This is a test message."
}
```

**cURL Example (Linux/macOS)**:

```sh
curl -X POST http://localhost:8080/api/process \
-H "Authorization: Bearer <your-jwt-token>" \
-H "Content-Type: application/json" \
-d '{"text": "This is a test message."}'
```

**cURL Example (Windows)**:

```cmd
curl -X POST http://localhost:8080/api/process ^
-H "Authorization: Bearer <your-jwt-token>" ^
-H "Content-Type: application/json" ^
-d "{\"text\": \"This is a test message.\"}"
```

#### P.S Flyway migration file is in ```auth-api/src/main/resources/db/``` folder