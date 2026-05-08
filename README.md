# Franchise Management System

## Descripción General

Solución compuesta por dos microservicios independientes que gestionan franquicias, sucursales, productos e inventario, con trazabilidad de operaciones mediante mensajería asíncrona y auditoría persistida en DynamoDB.

### Microservicios

- **ms-franchise**: Responsable de la gestión del dominio principal: franquicias, sucursales y productos. Publica eventos en SQS cada vez que se crea un nuevo producto.
- **ms-audit**: Responsable de consumir los mensajes SQS publicados por ms-franchise y almacenar el registro de auditoría en DynamoDB. Incluye un endpoint de consulta de los registros almacenados.

### Arquitectura

Ambos microservicios implementan arquitectura hexagonal (Ports & Adapters) con programación reactiva usando Spring WebFlux y Project Reactor.

```
ms-franchise
├── domain/model        → Entidades, puertos e interfaces
├── domain/usecase      → Casos de uso y lógica de negocio
└── infrastructure
    ├── entry-points    → Router Functions + Handlers (WebFlux)
    └── driven-adapters → R2DBC (PostgreSQL) + SQS Publisher

ms-audit
├── domain/model        → Entidades, puertos e interfaces
├── domain/usecase      → Casos de uso y lógica de negocio
└── infrastructure
    ├── entry-points    → Router Functions + Handlers + SQS Listener
    └── driven-adapters → DynamoDB
```

---

## Prerrequisitos

- Java 21+
- Docker y Docker Compose
- Terraform CLI
- AWS CLI

---

## Levantar el entorno local completo

Desde la raíz del repositorio ejecuta:

```bash
docker compose up --build
```

Este comando levanta todos los servicios necesarios:
- PostgreSQL
- LocalStack (SQS + DynamoDB)
- Terraform (crea la cola SQS y la tabla DynamoDB automáticamente)
- ms-franchise (puerto 8080)
- ms-audit (puerto 8081)

---

## Inicializar infraestructura Terraform en LocalStack

Si deseas ejecutar Terraform manualmente:

```bash
cd terraform
terraform init
terraform plan
terraform apply -auto-approve
```

Recursos que crea Terraform:
- Cola SQS: `product-created-queue`
- Tabla DynamoDB: `audit-events`

---

## Swagger UI

- **ms-franchise**: http://localhost:8080/swagger-ui.html
- **ms-audit**: http://localhost:8081/swagger-ui.html

---

## Ejecutar pruebas unitarias

Para ms-franchise:
```bash
cd ms-franchise
./gradlew test
```

Para ms-audit:
```bash
cd ms-audit
./gradlew test
```

---

## Variables de entorno

### ms-franchise
| Variable | Descripción | Valor por defecto |
|----------|-------------|-------------------|
| `SPRING_R2DBC_POSTGRESQL_HOST` | Host de PostgreSQL | `localhost` |
| `SPRING_R2DBC_POSTGRESQL_PORT` | Puerto de PostgreSQL | `5432` |
| `SPRING_R2DBC_POSTGRESQL_DATABASE` | Nombre de la base de datos | `franchise_db` |
| `SPRING_R2DBC_POSTGRESQL_USERNAME` | Usuario de PostgreSQL | `postgres` |
| `SPRING_R2DBC_POSTGRESQL_PASSWORD` | Contraseña de PostgreSQL | - |
| `SQS_ENDPOINT` | Endpoint de SQS | `http://localhost:4566` |
| `SQS_QUEUE_URL` | URL de la cola SQS | `http://localhost:4566/000000000000/product-created-queue` |
| `AWS_REGION` | Región de AWS | `us-east-1` |
| `AWS_ACCESS_KEY_ID` | Access Key de AWS | `test` |
| `AWS_SECRET_ACCESS_KEY` | Secret Key de AWS | `test` |

### ms-audit
| Variable | Descripción | Valor por defecto |
|----------|-------------|-------------------|
| `SQS_ENDPOINT` | Endpoint de SQS | `http://localhost:4566` |
| `SQS_QUEUE_URL` | URL de la cola SQS | `http://localhost:4566/000000000000/product-created-queue` |
| `DYNAMODB_ENDPOINT` | Endpoint de DynamoDB | `http://localhost:4566` |
| `AWS_REGION` | Región de AWS | `us-east-1` |
| `AWS_ACCESS_KEY_ID` | Access Key de AWS | `test` |
| `AWS_SECRET_ACCESS_KEY` | Secret Key de AWS | `test` |

---

## Estructura del repositorio

```
proyecto/
├── ms-franchise/               # Microservicio de franquicias
│   ├── domain/
│   │   ├── model/              # Entidades y puertos
│   │   └── usecase/            # Casos de uso
│   ├── infrastructure/
│   │   ├── entry-points/       # API REST (WebFlux)
│   │   └── driven-adapters/    # R2DBC + SQS
│   ├── applications/           # Configuración principal
│   └── Dockerfile
│
├── ms-audit/                   # Microservicio de auditoría
│   ├── domain/
│   │   ├── model/              # Entidades y puertos
│   │   └── usecase/            # Casos de uso
│   ├── infrastructure/
│   │   ├── entry-points/       # API REST + SQS Listener
│   │   └── driven-adapters/    # DynamoDB
│   ├── applications/           # Configuración principal
│   └── Dockerfile
│
├── terraform/                  # Infraestructura como código
│   ├── main.tf                 # Provider AWS + módulos
│   ├── variables.tf            # Variables de Terraform
│   ├── outputs.tf              # Outputs de Terraform
│   └── modules/
│       ├── sqs/                # Módulo de la cola SQS
│       └── dynamodb/           # Módulo de la tabla DynamoDB
│
└── docker-compose.yml          # Orquestación de todos los servicios
```