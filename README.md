# 🧩 Microservices Lab – SE4010  
## Current Trends in Software Engineering  
SLIIT – Year 4 Semester 2  

This project implements a complete Microservices Architecture using Spring Boot, Spring Cloud Gateway, Docker, and REST APIs.

All services are containerized and communicate through an API Gateway.

---

# 🏗 System Architecture

Client (Postman / Browser)  
        ↓  
API Gateway (Port 8080)  
        ↓  
--------------------------------------  
Item Service      (Port 8081)  
Order Service     (Port 8082)  
Payment Service   (Port 8083)  

Services DO NOT communicate directly.  
All requests are routed through the API Gateway.

---

# ⚙️ Technologies Used

- Java 17  
- Spring Boot 3.2.5  
- Spring Cloud 2023.0.1  
- Spring Cloud Gateway  
- Maven  
- Docker  
- Docker Compose  
- Postman  
