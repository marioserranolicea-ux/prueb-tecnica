# 📦 Product Service API

Este servicio expone un endpoint REST para buscar productos en la base de datos MongoDB y devolverlos como DTO enriquecidos con información de inventario.

---

## 🚀 Endpoint principal

**URL:**
GET http://localhost:8080/api/v1/products/search?query={texto}


**Ejemplo:**
GET http://localhost:8080/api/v1/products/search?query=iPhone


---

## 📌 Parámetros

- **query** *(String, requerido)*: texto de búsqueda que se compara contra los campos `title` y `description` del producto.

---

## 📤 Respuesta

La respuesta es una lista de objetos `ProductResponse` con los siguientes campos:

```json
[
  {
    "id": "EXT-001",
    "name": "iPhone 13 128GB",
    "description": "Smartphone Apple...",
    "price": 18999.99,
    "stock": 15,
    "inventoryStatus": "In Stock"
  }
]

id: Identificador del producto (mapeado desde _id en MongoDB).

name: Nombre del producto (mapeado desde title).

description: Descripción del producto.

price: Precio convertido a BigDecimal.

stock: Cantidad disponible en inventario (consultada vía inventoryClient).

inventoryStatus: Estado del inventario (In Stock o Out of Stock).

curl -X GET "http://localhost:8080/api/v1/products/search?query=iPhone" \
     -H "Accept: application/json"