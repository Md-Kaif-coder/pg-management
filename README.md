# 🏠 PG Management System

A production-style backend REST API for managing Paying Guest (PG) properties, rooms, beds, tenants, allocations, payments, complaints, and administrative operations.

Built using **Spring Boot, Spring Security, JWT, Spring Data JPA, Hibernate, and MySQL**.

---

## 📌 Overview

The PG Management System is a secure and modular backend application designed to simplify the management of PG properties and their day-to-day operations.

The system provides APIs for:

- Property management
- Room and bed management
- Tenant management
- Tenant-bed allocation
- Checkout management
- Payment tracking
- Complaint management
- Dashboard statistics
- Administrative operations

The project focuses on **real-world backend engineering concepts** such as authentication, authorization, ownership security, business-rule validation, exception handling, pagination, and API documentation.

---

## ✨ Key Features

- 🔐 JWT-based authentication
- 🔑 BCrypt password hashing
- 👥 Role-Based Access Control (RBAC)
- 🛡️ Ownership-based authorization
- 🏠 Property CRUD operations
- 🚪 Room CRUD operations
- 🛏️ Bed CRUD operations
- 👤 Tenant CRUD operations
- 📋 Tenant-bed allocation
- 🔄 Checkout management
- 💰 Payment management
- 📝 Complaint management
- 📊 Dashboard summary
- 🔎 Property search
- 📄 Pagination
- ✅ Request validation
- ❌ Global exception handling
- 📚 Swagger / OpenAPI documentation
- 🔒 Protected REST APIs

---

## 🛠️ Tech Stack

| Technology | Purpose |
|------------|---------|
| Java | Programming Language |
| Spring Boot | Backend Framework |
| Spring Security | Authentication & Authorization |
| JWT | Stateless Authentication |
| BCrypt | Password Hashing |
| Spring Data JPA | Data Access |
| Hibernate | ORM |
| MySQL | Relational Database |
| Maven | Build & Dependency Management |
| Swagger / OpenAPI | API Documentation |

---

## 🏗️ Backend Architecture

The application follows a layered architecture:

```text
                    Client
                      │
                      ▼
              Spring Boot REST API
                      │
          ┌───────────┴───────────┐
          │                       │
          ▼                       ▼
   Spring Security          Controller Layer
   JWT + RBAC                      │
                                  ▼
                           Service Layer
                           Business Logic
                                  │
                                  ▼
                         Repository Layer
                         Spring Data JPA
                                  │
                                  ▼
                              MySQL DB
