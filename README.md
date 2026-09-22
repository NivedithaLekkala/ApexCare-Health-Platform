# ApexCare Health Systems - Microservices Platform

Services:
- Eureka Server: 8761
- API Gateway: 8080
- Auth Service: 8081
- Patient Service: 8082
- Appointment Service: 8083
- Billing Service: 8084

Stack:
- Java 17
- Spring Boot 3.3.5
- Spring Cloud 2023.0.3
- PostgreSQL
- Spring Data JPA
- Spring Security + JWT
- Eureka Discovery
- Spring Cloud Gateway
- OpenFeign
- Maven

## Database
Create these PostgreSQL databases:
- authdb
- patientdb
- appointmentdb
- billingdb

Default local PostgreSQL URL is `jdbc:postgresql://localhost:5432/<db>`.
Update username/password in each service's `application.yml`.

## Run order
1. Eureka Server
2. Auth Service
3. Patient Service
4. Billing Service
5. Appointment Service
6. API Gateway

Open Eureka: http://localhost:8761

## Main API examples
Register:
POST http://localhost:8080/auth/register
```json
{"username":"admin","password":"admin123","role":"USER"}
```

Login:
POST http://localhost:8080/auth/login
```json
{"username":"admin","password":"admin123"}
```

Use the returned JWT as:
`Authorization: Bearer <token>`

Patient:
POST http://localhost:8080/patients

Appointment:
POST http://localhost:8080/appointments

Billing:
POST http://localhost:8080/bills
