# 📨 Spring Boot RabbitMQ Notification Microservices

A fully working example demonstrating **asynchronous communication** between microservices using **RabbitMQ** and **Spring Boot**.  
This setup includes a **Producer Service** that publishes messages and a **Notification Service** that consumes those messages and sends emails via SMTP.

---

## 🧠 Architecture Overview

┌──────────────────────┐ ┌──────────────────────┐ ┌──────────────────────┐
│ User / Producer │ ───────▶ │ RabbitMQ │ ───────▶ │ Notification MS │
│ (Spring Boot App) │ │ (Message Broker) │ │ (Consumes & Sends) │
└──────────────────────┘ └──────────────────────┘ └──────────────────────┘


- **Producer Service** (`user-service`): Sends notification messages to RabbitMQ.
- **Notification Service** (`notification-service`): Listens to the queue and sends emails.
- **RabbitMQ**: Acts as a message broker between the services.

---

## ⚙️ Features

✅ Microservice communication using RabbitMQ  
✅ Topic Exchange routing  
✅ JSON message serialization with Jackson  
✅ Email delivery via SMTP (configurable)  
✅ Dead-letter queue setup for failed messages  
✅ Fully asynchronous and decoupled design  

---

## 🧩 Tech Stack

| Component | Technology |
|------------|-------------|
| Framework | Spring Boot 3+ |
| Message Broker | RabbitMQ |
| Build Tool | Maven |
| Messaging | AMQP |
| Email | Spring Boot Mail Starter (SMTP) |
| Runtime | Java 17+ |

---

## 🚀 Getting Started

### 1️⃣ Run RabbitMQ
You can use Docker (recommended):

```bash
docker run -d --name rabbitmq \
  --hostname my-rabbit \
  -p 5672:5672 \
  -p 15672:15672 \
  rabbitmq:3-management
```

### 2️⃣ Configure SMTP (in notification-service/src/main/resources/application.yml/properties)
spring:
  mail:
    host: smtp.gmail.com
    port: 587
    username: your@gmail.com
    password: your-app-password
    properties:
      mail.smtp.auth: true
      mail.smtp.starttls.enable: true

### 3️⃣ Start Services
**Run Notification Service** (Consumer) first:

cd **notification-service**
mvn spring-boot:run

Then run **Producer Service**:

cd **../user-service**
mvn spring-boot:run


### 4️⃣ Trigger a Notification

**Send a POST request to the Producer**:

curl -X POST http://localhost:8080/api/v1/notify/email \
  -H "Content-Type: application/json" \
  -d '{
        "type": "EMAIL",
        "to": "test@example.com",
        "subject": "RabbitMQ Test",
        "body": "Hello from RabbitMQ microservice!"
      }'

