# 📦 Inventory Service API

Este servicio expone un endpoint REST para buscar stock de productos.

---

## 🚀 Endpoint principal

**URL:**
GET http://localhost:8080/api/v1/inventory/{productId}


**Ejemplo:**
http://localhost:8080/api/v1/inventory/EXT-0019


---

## 📌 Parámetros

- **productId** *(String, requerido)*: product id del producto solicitado

---

## 📤 Respuesta

La respuesta es una lista de objetos `ProductResponse` con los siguientes campos:

```json
{
  "productId": "EXT-001",
  "stock": 10
}


curl -X GET "http://localhost:8081/api/v1/inventory/EXT-001" \
     -H "Accept: application/json"