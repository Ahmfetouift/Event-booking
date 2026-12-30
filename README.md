# Event Booking - Microservices

Team: *team name* - *member names*

## Run
    docker compose up --build

All requests go to the gateway: http://localhost:8080

## Services
| Service | Owner | Port | Main endpoints | Calls |
|---|---|---|---|---|
| api-gateway | | 8080 | /api/** | all services |
| user-service | Member A | 8081 | POST, GET /api/users, GET /api/users/{id} | - |
| event-service | Member B | 8082 | POST, GET /api/events, GET /api/events/{id}, POST /api/events/{id}/reserve?seats=n | - |
| booking-service | Member C | 8083 | POST, GET /api/bookings, GET /api/bookings/{id} | user-service, event-service |

## Architecture
```mermaid
flowchart LR
  C[Client] --> G[api-gateway]
  G --> U[user-service]
  G --> E[event-service]
  G --> B[booking-service]
  B --> U
  B --> E
```

## Contract
| Call | Success | Errors |
|---|---|---|
| GET /api/users/{id} | 200 {id,name,email} | 404 |
| POST /api/events/{id}/reserve?seats=n | 204 | 400, 404, 409 |

booking-service turns 404 into 404, 409 into 409, and any other failure into 503.

Error format: {timestamp, status, error, message, path}
