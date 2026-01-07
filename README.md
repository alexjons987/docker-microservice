# Microservice system with Docker Compose and isolated networks
### Objective
* Run multiple Spring Boot services simultaneously with Docker Compose
* Understand how Docker networks can be used for service isolation
* Ensure that only selected services have access to the database
* Use volumes for persistent data
* Start the entire system with one command

---

### System description
The system should consist of:
* **Two Spring Boot services**
  * `api-public`
  * `api-internal`
* **A database**
* **Two separate Docker networks**
  * A public network
  * An internal network
* **A persistent Docker volume for the database**

Everything should be started via `docker-compose.yml`.

---

### Architecture requirements
#### Network
* `api-public` should only be on a **public network**
* `api-internal` and the database should be on an **internal network**
* `api-public` must not be able to communicate with the database

This should be solved **only with Docker networks**, not with code.

---

### Services
#### 1. API-public (Spring Boot)
Create a Spring Boot application that:
* Runs on port `8080`
* Has at least one endpoint, e.g.
  * `GET /status` → returns `"PUBLIC OK"`
* May not perform any database operations
* Has its own Dockerfile
#### 2. API-internal (Spring Boot)
Create a Spring Boot application that:
* Runs on port `8081`
* Has at least one endpoint, e.g.
  * `GET /status` → returns `"INTERNAL OK"`
* Performs a simple database operation:
  * e.g. `SELECT 1` or save/read a row
* Has its own Dockerfile
* Connects to the database via **service name**, e.g. `db:5432` or `db:3306`
* Do **not use localhost** for database calls
#### 3. Database
* MySQL
* Should:
  * Not be exposed with `ports`
  * Only be accessible via the internal network
* Should use a **named volume** for persistent data

---

### Docker Compose requirements
`docker-compose.yml` should contain:
* At least three services:
  * `api-public`
  * `api-internal`
  * `db`
* At least two networks:
  * `public-net`
  * `internal-net`
* A named volume for the database

#### Rules
* `api-public` must **not** be on the same network as the database
* Only `api-internal` may communicate with the database
* The database should not be exposed externally

---

### Volumes
* The database should use a named volume

Data should remain after:
* `docker compose down`
* `docker compose up`

---

### Start the system
The entire system should be able to be started with: `docker compose up --build`

---

### Verification
You should be able to show that:
* Both Spring Boot services start correct
* `api-internal` can communicate with database
* `api-public` **cannot** communicate with database
* Data remains after container restart

---

### Testing instructions
1. Start the system
2. Call: `api-public /status` and `api-internal /status`
3. Verify database access via `api-internal`
4. Stop the containers
5. Restart
6. Verify data remains
