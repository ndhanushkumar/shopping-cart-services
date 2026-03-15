# Shopping Cart Service

Spring Boot WebFlux microservice for managing shopping carts. Backed by MongoDB.

## Prerequisites
- Java 17+
- Maven
- MongoDB running on `localhost:27017`

## Setup & Run

```bash
git clone https://github.com/ndhanushkumar/shopping-cart-services.git
cd shopping-cart-services
./mvnw spring-boot:run
```

Runs on **http://localhost:7070**

## API Endpoints

| Method | Endpoint | Description |
|---|---|---|
| POST | `/shopping-cart/create-cart` | Create a new cart |
| GET | `/shopping-cart/retrieve-cart/{cartId}` | Get cart by ID |
| POST | `/shopping-cart/update-cart` | Add/remove items (ADD, REMOVE, DELETE) |
| DELETE | `/shopping-cart/delete-cart/{cartId}` | Delete a cart |

## Action Types for update-cart
| Action | Effect |
|---|---|
| `ADD` | Adds product / increments quantity |
| `REMOVE` | Decrements quantity by 1 |
| `DELETE` | Removes product entirely |
