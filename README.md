# Student Management REST API

## Requirements
- JDK 17 or newer
- Maven 3.6.3 or newer (or IntelliJ IDEA, which includes Maven)

## Run
    mvn spring-boot:run
Or open the folder in IntelliJ and run `StudentApiApplication`.
The server starts at http://localhost:8080

## Endpoints
| Method | URL | Success | Errors |
|---|---|---|---|
| POST | /api/students | 201 | 400, 409 |
| GET | /api/students | 200 | |
| GET | /api/students/{id} | 200 | 404 |
| PUT | /api/students/{id} | 200 | 400, 404 |
| DELETE | /api/students/{id} | 200 | 404 |

## Test with Postman
Import `postman/StudentAPI.postman_collection.json` and send requests 1 to 5 in order.
Data is kept in memory, so restarting the app clears it.
