# Backend API Documentation

This document describes the REST APIs implemented in the `11_Backe_End` Spring Boot module.

Base path: `/api/v1`
Content type: `application/json`

---

## Table of Contents

- [Customer Management](#customer-management)
  - [Get All Customers](#get-all-customers)
  - [Get Customer by ID](#get-customer-by-id)
  - [Create New Customer](#create-new-customer)
  - [Update Customer](#update-customer)
  - [Delete Customer](#delete-customer)
- [Item Management](#item-management)
  - [Get All Items](#get-all-items)
  - [Get Item by Code](#get-item-by-code)
  - [Create New Item](#create-new-item)
  - [Update Item](#update-item)
  - [Delete Item](#delete-item)
- [Order Management](#order-management)
  - [Get All Orders](#get-all-orders)
  - [Get Order by ID](#get-order-by-id)
  - [Place New Order](#place-new-order)
  - [Update Order Status](#update-order-status)
  - [Delete Order](#delete-order)
- [Common Error Responses](#common-error-responses)
- [DTO Models](#dto-models)

---

## Customer Management

### Get All Customers
- Method: `GET`
- Route: `/api/v1/customers`
- Request: none
- Response (200 OK):

```json
[
  {
    "customerId": "C001",
    "customerName": "Hemal",
    "phoneNumber": "0776655444",
    "address": "No.34, Galle Road, Colombo 03"
  }
]
```

Curl example:

```bash
curl -X GET "http://<host>/api/v1/customers"
```

---

### Get Customer by ID
- Method: `GET`
- Route: `/api/v1/customers/{customerId}`
- Request: none
- Response (200 OK):

```json
{
  "customerId": "C001",
  "customerName": "Hemal",
  "phoneNumber": "0776655444",
  "address": "No.34, Galle Road, Colombo 03"
}
```

- Response (404 Not Found):

```json
{ "message": "Customer not found" }
```

Curl example:

```bash
curl -X GET "http://<host>/api/v1/customers/C001"
```

---

### Create New Customer
- Method: `POST`
- Route: `/api/v1/customers`
- Headers: `Content-Type: application/json`
- Request body:

```json
{
  "customerId": "C004",
  "customerName": "John Doe",
  "phoneNumber": "0123456789",
  "address": "123 Main Street, City"
}
```

- Response (201 Created):

```json
{
  "customerId": "C004",
  "customerName": "John Doe",
  "phoneNumber": "0123456789",
  "address": "123 Main Street, City"
}
```

- Response (400 Bad Request):

```json
{ "message": "Customer name, phone number, and address are required" }
```

Curl example:

```bash
curl -X POST "http://<host>/api/v1/customers" -H "Content-Type: application/json" -d '{"customerId":"C004","customerName":"John Doe","phoneNumber":"0123456789","address":"123 Main Street, City"}'
```

---

### Update Customer
- Method: `PUT`
- Route: `/api/v1/customers/{customerId}`
- Headers: `Content-Type: application/json`
- Request body:

```json
{
  "customerId": "C001",
  "customerName": "Hemal Updated",
  "phoneNumber": "0776655444",
  "address": "No.34, Galle Road, Colombo 03"
}
```

- Response (200 OK): updated resource JSON
- Response (404 Not Found):

```json
{ "message": "Customer not found" }
```

Curl example:

```bash
curl -X PUT "http://<host>/api/v1/customers/C001" -H "Content-Type: application/json" -d '{"customerId":"C001","customerName":"Hemal Updated","phoneNumber":"0776655444","address":"No.34, Galle Road, Colombo 03"}'
```

---

### Delete Customer
- Method: `DELETE`
- Route: `/api/v1/customers/{customerId}`
- Request: none
- Response (204 No Content): none
- Response (404 Not Found):

```json
{ "message": "Customer not found" }
```

Curl example:

```bash
curl -X DELETE "http://<host>/api/v1/customers/C001"
```

---

## Item Management

### Get All Items
- Method: `GET`
- Route: `/api/v1/items`
- Request: none
- Response (200 OK):

```json
[
  {
    "itemCode": "I001",
    "itemName": "Mouse",
    "description": "Wireless optical mouse with USB receiver",
    "unitPrice": 100.00,
    "quantityOnHand": 10
  }
]
```

Curl example:

```bash
curl -X GET "http://<host>/api/v1/items"
```

---

### Get Item by Code
- Method: `GET`
- Route: `/api/v1/items/{itemCode}`
- Request: none
- Response (200 OK):

```json
{
  "itemCode": "I001",
  "itemName": "Mouse",
  "description": "Wireless optical mouse with USB receiver",
  "unitPrice": 100.00,
  "quantityOnHand": 10
}
```

- Response (404 Not Found):

```json
{ "message": "Item not found" }
```

Curl example:

```bash
curl -X GET "http://<host>/api/v1/items/I001"
```

---

### Create New Item
- Method: `POST`
- Route: `/api/v1/items`
- Headers: `Content-Type: application/json`
- Request body:

```json
{
  "itemCode": "I004",
  "itemName": "USB Cable",
  "description": "High-speed USB 3.0 cable",
  "unitPrice": 50.00,
  "quantityOnHand": 100
}
```

- Response (201 Created): created item JSON
- Response (400 Bad Request):

```json
{ "message": "Item code, name, price, and quantity are required" }
```

Curl example:

```bash
curl -X POST "http://<host>/api/v1/items" -H "Content-Type: application/json" -d '{"itemCode":"I004","itemName":"USB Cable","description":"High-speed USB 3.0 cable","unitPrice":50.00,"quantityOnHand":100}'
```

---

### Update Item
- Method: `PUT`
- Route: `/api/v1/items/{itemCode}`
- Headers: `Content-Type: application/json`
- Request body:

```json
{
  "itemCode": "I001",
  "itemName": "Mouse Updated",
  "description": "Wireless optical mouse with USB receiver",
  "unitPrice": 120.00,
  "quantityOnHand": 15
}
```

- Response (200 OK): updated item JSON
- Response (404 Not Found):

```json
{ "message": "Item not found" }
```

Curl example:

```bash
curl -X PUT "http://<host>/api/v1/items/I001" -H "Content-Type: application/json" -d '{"itemCode":"I001","itemName":"Mouse Updated","description":"Wireless optical mouse with USB receiver","unitPrice":120.00,"quantityOnHand":15}'
```

---

### Delete Item
- Method: `DELETE`
- Route: `/api/v1/items/{itemCode}`
- Request: none
- Response (204 No Content): none
- Response (404 Not Found):

```json
{ "message": "Item not found" }
```

Curl example:

```bash
curl -X DELETE "http://<host>/api/v1/items/I001"
```

---

## Order Management

### Get All Orders
- Method: `GET`
- Route: `/api/v1/orders`
- Request: none
- Response (200 OK):

```json
[
  {
    "orderId": "ORD001",
    "customerId": "C001",
    "orderDate": "2024-02-12",
    "subTotal": 1000.00,
    "discount": 50.00,
    "total": 950.00,
    "orderDetails": [
      {
        "itemCode": "I001",
        "quantity": 5,
        "unitPrice": 100.00
      }
    ]
  }
]
```

Curl example:

```bash
curl -X GET "http://<host>/api/v1/orders"
```

---

### Get Order by ID
- Method: `GET`
- Route: `/api/v1/orders/{orderId}`
- Request: none
- Response (200 OK):

```json
{
  "orderId": "ORD001",
  "customerId": "C001",
  "orderDate": "2024-02-12",
  "subTotal": 1000.00,
  "discount": 50.00,
  "total": 950.00,
  "orderDetails": [
    {
      "itemCode": "I001",
      "quantity": 5,
      "unitPrice": 100.00
    }
  ]
}
```

- Response (404 Not Found):

```json
{ "message": "Order not found" }
```

Curl example:

```bash
curl -X GET "http://<host>/api/v1/orders/ORD001"
```

---

### Place New Order
- Method: `POST`
- Route: `/api/v1/orders`
- Headers: `Content-Type: application/json`
- Request body:

```json
{
  "customerId": "C001",
  "orderDetails": [
    { "itemCode": "I001", "quantity": 2, "unitPrice": 100.00 },
    { "itemCode": "I002", "quantity": 1, "unitPrice": 200.00 }
  ],
  "subTotal": 400.00,
  "discount": 20.00,
  "total": 380.00
}
```

Behavior notes:
- Service validates that `customerId` exists.
- Validates each `itemCode` exists and quantityOnHand is sufficient.
- Decrements each `Item.quantityOnHand` by ordered quantity.
- Persists order and details in a single transaction.

- Response (201 Created): newly created order JSON (see example above)
- Response (400 Bad Request): validation failure or missing fields

Curl example:

```bash
curl -X POST "http://<host>/api/v1/orders" -H "Content-Type: application/json" -d '{"customerId":"C001","orderDetails":[{"itemCode":"I001","quantity":2,"unitPrice":100.00},{"itemCode":"I002","quantity":1,"unitPrice":200.00}],"discount":20.00}'
```

---

### Update Order Status
- Method: `PUT`
- Route: `/api/v1/orders/{orderId}`
- Headers: `Content-Type: application/json`
- Request body:

```json
{ "status": "COMPLETED" }
```

Note: the current `Orders` entity in the codebase does not contain a `status` field. To fully support this endpoint you can add a `status` property to `Orders` (e.g. `private String status;`) and update `OrdersServiceImpl.updateOrderStatus` to persist it.

- Response (200 OK):

```json
{ "orderId": "ORD001", "status": "COMPLETED", "message": "Order updated successfully" }
```

- Response (404 Not Found):

```json
{ "message": "Order not found" }
```

Curl example:

```bash
curl -X PUT "http://<host>/api/v1/orders/ORD001" -H "Content-Type: application/json" -d '{"status":"COMPLETED"}'
```

---

### Delete Order
- Method: `DELETE`
- Route: `/api/v1/orders/{orderId}`
- Request: none
- Response (204 No Content): none
- Response (404 Not Found):

```json
{ "message": "Order not found" }
```

Curl example:

```bash
curl -X DELETE "http://<host>/api/v1/orders/ORD001"
```

---

## Common Error Responses

- 400 Bad Request

```json
{ "message": "Invalid request data", "errors": [] }
```

- 404 Not Found

```json
{ "message": "Resource not found" }
```

- 500 Internal Server Error

```json
{ "message": "An error occurred on the server" }
```

---

## DTO Models

### CustomerDto
```json
{
  "customerId": "C001",
  "customerName": "Hemal",
  "phoneNumber": "0776655444",
  "address": "No.34, Galle Road, Colombo 03"
}
```

### ItemDto
```json
{
  "itemCode": "I001",
  "itemName": "Mouse",
  "description": "Wireless optical mouse with USB receiver",
  "unitPrice": 100.00,
  "quantityOnHand": 10
}
```

### OrderDetailDto
```json
{
  "itemCode": "I001",
  "quantity": 2,
  "unitPrice": 100.00
}
```

### OrdersDto
```json
{
  "orderId": "ORD001",
  "customerId": "C001",
  "orderDate": "2024-02-12",
  "subTotal": 400.00,
  "discount": 20.00,
  "total": 380.00,
  "orderDetails": [ /* OrderDetailDto */ ]
}
```

---

## Notes & Next Steps
- If you want an OpenAPI/Swagger JSON/YAML file, I can generate one from this specification.
- I can also add a `status` field to `Orders` and update the service to persist status updates.
- If you'd like, I can create a Postman collection or runnable examples.

---

File created: `11_Backe_End/API_DOCUMENTATION.md`

