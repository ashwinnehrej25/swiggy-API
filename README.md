# Swiggy API

## Project Description

The Swiggy API is a Spring Boot RESTful application developed to manage food orders and payments. The project follows a layered architecture using Controller, Service, Repository, and Entity layers. Data is stored in the H2 in-memory database using Spring Data JPA.

---

## Technologies Used

- Java 17
- Spring Boot
- Spring Web
- Spring Data JPA
- H2 Database
- Maven
- Lombok

---

## Project Structure

```
src
└── main
    ├── java
    │   └── com.skillfirstlab.swiggy
    │       ├── controller
    │       │     ├── OrderController.java
    │       │     └── PaymentController.java
    │       │
    │       ├── service
    │       │     ├── OrderService.java
    │       │     └── PaymentService.java
    │       │
    │       ├── repository
    │       │     ├── OrderRepository.java
    │       │     └── PaymentRepository.java
    │       │
    │       ├── entity
    │       │     ├── Order.java
    │       │     └── Payment.java
    │       │
    │       └── SwiggyApplication.java
    │
    └── resources
          └── application.properties
```

---

## Features

### Order Management

- Create Order
- View All Orders
- View Order by ID
- Update Order
- Delete Order

### Payment Management

- Create Payment
- View All Payments
- View Payment by ID
- Update Payment
- Delete Payment

---

## API Endpoints

### Order API

| Method | Endpoint | Description |
|---------|----------|-------------|
| POST | `/api/orders` | Create a new order |
| GET | `/api/orders` | Get all orders |
| GET | `/api/orders/{id}` | Get order by ID |
| PUT | `/api/orders/{id}` | Update an order |
| DELETE | `/api/orders/{id}` | Delete an order |

---

### Payment API

| Method | Endpoint | Description |
|---------|----------|-------------|
| POST | `/api/payments` | Create a payment |
| GET | `/api/payments` | Get all payments |
| GET | `/api/payments/{id}` | Get payment by ID |
| PUT | `/api/payments/{id}` | Update a payment |
| DELETE | `/api/payments/{id}` | Delete a payment |

---

## Sample Order Request

```json
{
    "customerName": "Ashwin",
    "foodName": "Chicken Biryani",
    "quantity": 2,
    "totalAmount": 500,
    "orderStatus": "PLACED"
}
```
<img width="1917" height="1078" alt="image" src="https://github.com/user-attachments/assets/12efd297-6150-4f38-8d75-7e521260b63e" />

---

## Sample Payment Request

```json
{
    "orderId": 1,
    "amount": 500,
    "paymentMethod": "UPI",
    "paymentStatus": "SUCCESS"
}
```
<img width="1918" height="1073" alt="image" src="https://github.com/user-attachments/assets/950d8755-1030-48dc-88bd-22128b0a9911" />

---

## H2 Database

Open the H2 Console:

```
http://localhost:8080/h2-console
```

### Database Configuration

```
JDBC URL : jdbc:h2:mem:swiggydb
Username : sa
Password : (leave empty)
```

---

## How to Run

1. Clone the repository.
2. Open the project in IntelliJ IDEA.
3. Run the `SwiggyApplication` class.
4. Open Postman and test the APIs.
5. Open the H2 Console to verify the stored data.

---
#OUTPUT
<img width="1133" height="637" alt="image" src="https://github.com/user-attachments/assets/02636384-721d-4a98-b81e-104889c02855" />

<img width="1403" height="567" alt="image" src="https://github.com/user-attachments/assets/a399c693-cb85-4a23-b707-1cfcb64e28a7" />

## Author
REG: 212225220014


**K. Ashwin Nehrej**

Saveetha Engineering College

Department of Information Technology
