# Fleet Management PoC - Volvo Trucks
## REST API vs GraphQL Gateway

Examensarbete: Hasan Alomar | Javautvecklare | Volvo Trucks

---

## Projektstruktur

```
fleet-management-poc/
├── truck-service/      → Port 8081  (Lastbilsdata)
├── driver-service/     → Port 8082  (Förardata)
├── gps-service/        → Port 8083  (GPS-positionsdata)
├── rest-gateway/       → Port 8084  (Traditionell REST Gateway)
└── graphql-gateway/    → Port 8085  (Modern GraphQL Gateway)
```

---

## Hur du startar projektet

Starta ALLA fem tjänster separat i IntelliJ eller med Maven:

```bash
# Terminal 1
cd truck-service && mvn spring-boot:run

# Terminal 2
cd driver-service && mvn spring-boot:run

# Terminal 3
cd gps-service && mvn spring-boot:run

# Terminal 4
cd rest-gateway && mvn spring-boot:run

# Terminal 5
cd graphql-gateway && mvn spring-boot:run
```

---

## Testa med Postman - REST API

### Mikrotjänsterna direkt:
```
GET http://localhost:8081/trucks
GET http://localhost:8081/trucks/T001
GET http://localhost:8082/drivers
GET http://localhost:8082/drivers/D001
GET http://localhost:8082/drivers/byTruck/T001
GET http://localhost:8083/gps
GET http://localhost:8083/gps/T001
```

### REST Gateway (3 interna anrop per request):
```
GET http://localhost:8084/fleet/T001
GET http://localhost:8084/fleet/T002
GET http://localhost:8084/fleet/T003
```

---

## Testa med GraphiQL - GraphQL

Öppna webbläsaren: http://localhost:8085/graphiql

### Query 1 - Minimalt payload (bara vad vi behöver):
```graphql
query {
  fleetView(truckId: "T001") {
    truck {
      registrationNumber
      batteryLevel
    }
  }
}
```

### Query 2 - Kombinerad vy i ETT anrop:
```graphql
query {
  fleetView(truckId: "T001") {
    truck {
      registrationNumber
      batteryLevel
      status
    }
    driver {
      firstName
      lastName
      phoneNumber
    }
    gps {
      currentCity
      speed
      distanceToDestination
    }
  }
}
```

### Query 3 - All data:
```graphql
query {
  fleetView(truckId: "T001") {
    truck {
      id
      registrationNumber
      brand
      model
      batteryLevel
      status
      mileage
      lastService
    }
    driver {
      id
      firstName
      lastName
      licenseType
      yearsExperience
      status
    }
    gps {
      latitude
      longitude
      speed
      currentCity
      estimatedArrival
    }
  }
}
```

---

## Benchmarking med JMeter

Skapa två Test Plans i JMeter:

### REST Test:
- Method: GET
- URL: http://localhost:8084/fleet/T001
- Threads: 10 användare
- Loop: 10 gånger = 100 requests

### GraphQL Test:
- Method: POST
- URL: http://localhost:8085/graphql
- Header: Content-Type: application/json
- Body:
```json
{
  "query": "{ fleetView(truckId: \"T001\") { truck { registrationNumber batteryLevel status } driver { firstName lastName } gps { currentCity speed } } }"
}
```

### Mät och jämför:
1. Average response time (ms)
2. Min/Max response time (ms)  
3. Throughput (requests/sec)
4. Payload size (bytes) - se i Postman

---

## Mock-data i systemet

| ID   | Lastbil          | Förare           | Stad       | Batteri |
|------|-----------------|-----------------|------------|---------|
| T001 | ABC 123 FH Electric | Erik Johansson  | Göteborg   | 78%     |
| T002 | DEF 456 FM Electric | Maria Lindqvist | Stockholm  | 23%     |
| T003 | GHI 789 FH Diesel   | Ahmed Hassan    | Malmö      | 100%    |
