# Leaf & Ladle 🍃🥄

**Leaf & Ladle** is a Spring Boot-based food ordering and canteen management backend designed to bridge the gap between local canteens/hotels and customers, with specialized features tailored for college students.

---

## 📌 About the Project

Leaf & Ladle allows canteens (ranging from small campus eateries to larger hotels/restaurants) to register on the platform and serve customers. While open to everyone, the platform places a strong emphasis on **student convenience** by offering student-specific services and a customized delivery addressing system.

### Key Highlights
* **Canteen & Hotel Registration:** Support for both traditional canteens and full-scale hotels/restaurants to onboard and manage their offerings.
* **Student-Centric Location Model:** Beyond standard street addresses, students can provide specific campus delivery details, including:
  * College Name
  * Hostel Name
  * Room Number
* **Clean Layered Architecture:** Built with maintainability and scalability in mind using standard Spring Boot design patterns.

---

## 🏗️ Architecture

The backend strictly follows a **Layered Architecture** to ensure a clean separation of concerns:

```text
Client Request
      │
      ▼
┌─────────────────┐
│ Controller Layer│  ── Handles HTTP requests, input validation, and responses
└────────┬────────┘
         │
         ▼
┌─────────────────┐
│  Service Layer  │  ── Contains core business logic and transaction management
└────────┬────────┘
         │
         ▼
┌─────────────────┐
│Repository Layer │  ── Manages database interactions and data persistence
└─────────────────┘
```

---

## 🛠️ Tech Stack

* **Framework:** Spring Boot (Java)
* **Security:** Spring Security, JWT (JSON Web Tokens), OAuth2 (Google)
* **Architecture:** RESTful API (Controller -> Service -> Repository)
* **Build Tool:** Maven
* **Database:** PostgreSQL

---

## 🚀 Current Implementation Status

The project is currently in active development. Here is what has been implemented so far:

* [x] Project setup with layered architecture (Controller, Service, Repository)
* [x] User Registration
* [x] Authentication & Authorization using **JWT**
* [x] Social Login via **Google OAuth2**

---

## 🗺️ Roadmap & Upcoming Features

* [ ] Canteen/Hotel profile management and menu CRUD operations
* [ ] Student profile extension (College, Hostel, Room Number management)
* [ ] Cart and Order placement workflow
* [ ] Order status tracking & delivery management
* [ ] Role-based access control (Admin, Canteen Owner, Canteen Staff, Student, General User)
* [ ] Payment gateway integration

---

Thanks
