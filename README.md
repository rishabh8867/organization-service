# Organization Service – Spring Boot REST API

This project provides a complete CRUD API for managing **Organizations**, including
auto-generated organizer codes, soft-delete support, timestamps, and status management.

---

## 🚀 Features

* Create, update, fetch, and soft-delete organizations
* Auto-generate unique `organizerCode` (e.g., ORG00001)
* Unique constraints on **email**, **phone**, **organizerCode**
* Automatic timestamps using `@PrePersist` and `@PreUpdate`
* Status enum: `ACTIVE`, `INACTIVE`
* Soft delete (`deleted = false/true`)

---

## 🏗 Tech Stack

* Java 17+
* Spring Boot 3.x
* Spring Data JPA (Hibernate)
* MySQL / PostgreSQL / H2 (any JPA DB supported)
* Lombok
* Postman (for testing)

---

## 📌 API Endpoints

### **1️⃣ Create Organization**

`POST /api/organizations`

Body:

```json
{
  "name": "ABC Pvt Ltd",
  "email": "abc@gmail.com",
  "phone": "9876543210",
  "businessType": "IT"
}
```

---

### **2️⃣ Get All Organizations**

`GET /api/organizations`

---

### **3️⃣ Get Organization by ID**

`GET /api/organizations/{id}`

---

### **4️⃣ Update Organization**

`PUT /api/organizations/{id}`

Body:

```json
{
  "name": "Updated Name",
  "email": "newmail@gmail.com",
  "phone": "9876543210",
  "businessType": "Tech"
}
```

---

### **5️⃣ Soft Delete Organization**

`DELETE /api/organizations/{id}`
(Sets `deleted = true` instead of removing the record)

---

## ▶ Run the Application

### **1. Configure DB**

In `application.properties`:

```
spring.datasource.url=jdbc:mysql://localhost:3306/organizations
spring.datasource.username=root
spring.datasource.password=xxxx
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
```

### **2. Build & Run**

```
mvn spring-boot:run
```

---

## 📂 Folder Structure

```
src/main/java
 └── com/example/organizers
      ├── controller
      ├── entity
      ├── service
      ├── repository
      └── dto
```

---

## 🧪 Testing

Import the included **Postman Collection** (`organization-service-postman.json`)
and test all available endpoints.

---

## 📄 License

This project is free to use for learning and development.
