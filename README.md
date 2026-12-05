# First Java CRUD REST

Vistula University · Team Project – IT  
Student ID: 73497

A Spring Boot REST API for managing customers. Customer data is stored in
an in-memory H2 database and resets when the application restarts.

## Run locally

Requires Java 17 or later. Run from the directory containing `pom.xml`.

```powershell
.\mvnw.cmd spring-boot:run
```

The API is available at `http://localhost:8080`.

## API endpoints

| Method | Path | Successful response |
| --- | --- | --- |
| GET | `/api/info` | `200` with the student ID, application name, and version |
| GET | `/api/customers` | `200` with all customers |
| GET | `/api/customers?name=John` | `200` with customers whose first or last name contains `John`, ignoring case |
| GET | `/api/customers/{id}` | `200` with the requested customer |
| POST | `/api/customers` | `201` with the new customer and a `Location` header |
| PUT | `/api/customers/{id}` | `200` with the updated customer |
| DELETE | `/api/customers/{id}` | `204` with no response body |
| GET | `/api/customers/statistics` | `200` with the current customer count and contributor student ID |

Invalid customer data returns `400 Bad Request`. A missing customer ID
returns `404 Not Found` when looking up, updating, or deleting a customer.

## Example requests

```powershell
curl.exe -i "http://localhost:8080/api/info"
curl.exe -i "http://localhost:8080/api/customers?name=John"

$body = '{"firstName":"John","lastName":"Smith","email":"john@example.com"}'
Invoke-WebRequest -UseBasicParsing -Uri 'http://localhost:8080/api/customers' -Method Post -ContentType 'application/json' -Body $body
```

## API screenshots


## Merged pull requests

- [My contribution to my partner's repository](https://github.com/vistula-team-project-71485/First-Java-CRUD-REST/pull/1)
- [My partner's contribution to my repository](https://github.com/vistula-team-project-73497/First-Java-CRUD-REST/pull/1)

Screenshots of the local application and API tests are in the [doc](doc/) directory.
