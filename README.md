# Personal Library (Spring Boot)

A Spring Boot web application for managing a personal book collection (CRUD).

## Features
- Server-side UI with Spring MVC + Thymeleaf
- Form validation
- Reading status & progress tracking
- Statistics dashboard
- REST API tested with Postman
- H2 database persistence (Spring Data JPA)

## Tech
Java, Spring Boot, Spring MVC, Spring Data JPA, Thymeleaf, H2, REST, Postman

## Run locally
1. `mvn clean install`
2. `mvn spring-boot:run`
3. Open: `http://localhost:8080/`
4. REST: `http://localhost:8080/api/carti`
5. H2 Console: `http://localhost:8080/h2`
 ## Screenshots

### Home
![Home](screenshots/Screenshot%202026-03-04%20224614.png)

### Books list
![Books list](screenshots/Screenshot%202026-03-04%20224633.png)

### Statistics
![Statistics](screenshots/Screenshot%202026-03-04%20224643.png)
