# Backend Test - Inventory Events

## Run DB
docker compose up -d

## Run API
mvn spring-boot:run

## POST /api/events
Ejemplo Transfer:

POST http://localhost:8080/api/events
Content-Type: application/json

{
"eventType": "TRANSFER",
"licenseId": 1,
"eventTimestamp": "2026-01-13T15:00:00Z",
"createdBy": "user@company.com",
"itemId": 200,
"sourceWarehouseId": 5,
"targetWarehouseId": 7,
"transferredQuantity": 20
}
