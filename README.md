# ProLink – LinkedIn Clone Microservices

ProLink is a LinkedIn-inspired social networking application built using a **microservices architecture** with Java and Spring Boot.

The project is designed to demonstrate real-world backend development concepts such as microservices, REST APIs, service discovery, API Gateway, database integration, and Spring Security.

---

## 🚀 Project Overview

ProLink is a backend-focused professional networking platform where users can:

- Register and manage their profiles
- Create and manage posts
- Build professional connections
- Apply for jobs
- Manage recruitment-related activities
- Communicate with different microservices through an API Gateway

The application is divided into multiple independent microservices.

---

## 🏗️ Architecture

```text
                         ┌──────────────────┐
                         │      Client      │
                         │  Postman / Web   │
                         └────────┬─────────┘
                                  │
                                  ▼
                         ┌──────────────────┐
                         │   API Gateway    │
                         │   Spring Cloud   │
                         └────────┬─────────┘
                                  │
                                  ▼
                         ┌──────────────────┐
                         │ Eureka Server    │
                         │ Service Discovery│
                         └────────┬─────────┘
                                  │
              ┌───────────────────┼────────────────────┐
              │                   │                    │
              ▼                   ▼                    ▼
       ┌─────────────┐     ┌─────────────┐     ┌─────────────┐
       │ User        │     │ Post        │     │ Network     │
       │ Service     │     │ Service     │     │ Service     │
       └─────────────┘     └─────────────┘     └─────────────┘
              │                   │                    │
              ▼                   ▼                    ▼
          MySQL DB            MySQL DB             MySQL DB

              ┌───────────────────────┐
              │                       │
              ▼                       ▼
       ┌─────────────┐        ┌─────────────┐
       │ Recruitment │        │ Application │
       │ Service     │        │ Service     │
       └─────────────┘        └─────────────┘
