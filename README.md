# Microservices Core (Product & Order)
Generated on 2025-10-28 19:57:11.205026

## Estructura
```
ecommerce/
└── backend/
    └── business-domain/
        ├── product-service/
        └── order-service/
```

## Cómo ejecutar
En cada carpeta (`product-service` y `order-service`):

```bash
mvn spring-boot:run
```

### Endpoints
- **product-service**
  - `POST /api/v1/products` – Crear
  - `GET  /api/v1/products/{id}` – Obtener por id

- **order-service**
  - `POST /api/v1/orders` – Crear pedido
    - Regla simulada: si `customerId` es `null` o `0` → 400
    - Regla simulada: si alguna `quantity > 5` → 400 (stock insuficiente)
