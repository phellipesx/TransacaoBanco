# 💳 Bank Transaction Processing System

Sistema distribuído para processamento de transações bancárias utilizando arquitetura orientada a eventos (Event-Driven Architecture), microsserviços e Apache Kafka.

O projeto simula o fluxo de autorização de transações financeiras, onde uma transação é criada, enviada para análise de fraude e posteriormente aprovada ou rejeitada de forma assíncrona.

---

# 🚀 Arquitetura

```text
                           Client
                              │
                              ▼
                   Transaction Service
                              │
                              │
                    Salva no PostgreSQL
                              │
                              ▼
               Kafka Topic: transaction-created
                              │
                              ▼
                     Fraud Service
                              │
          ┌───────────────────┴───────────────────┐
          │                                       │
          ▼                                       ▼
transaction-approved                  transaction-rejected
          │                                       │
          └───────────────────┬───────────────────┘
                              │
                              ▼
                  Transaction Service
                              │
                              ▼
                 Atualiza Status da Transação
```

---

# 🏗 Arquitetura do Projeto

```
bank-transaction-system/

├── transaction-service/
│
│   ├── controller/
│   ├── service/
│   ├── repository/
│   ├── entity/
│   ├── dto/
│   ├── kafka/
│   ├── config/
│   └── enums/
│
├── fraud-service/
│
│   ├── kafka/
│   ├── event/
│   ├── config/
│   └── service/
│
└── README.md
```

---

# 📌 Fluxo da Aplicação

## 1 - Criação da Transação

```
POST /transactions
```

Exemplo:

```json
{
    "clienteId": 10,
    "valor": 2500,
    "estabelecimento": "Amazon"
}
```

Ao criar a transação:

- salva no PostgreSQL
- status = **PENDING**
- publica evento no Kafka

```
transaction-created
```

---

## 2 - Análise de Fraude

O Fraud Service consome o evento.

Regra implementada:

```
valor <= 5000

APPROVED
```

```
valor > 5000

REJECTED
```

Após análise publica:

```
transaction-approved
```

ou

```
transaction-rejected
```

---

## 3 - Atualização

O Transaction Service recebe o evento e altera o status da transação para:

```
APPROVED
```

ou

```
REJECTED
```

---

# 📬 Kafka Topics

| Topic | Responsabilidade |
|--------|------------------|
| transaction-created | Nova transação |
| transaction-approved | Transação aprovada |
| transaction-rejected | Transação rejeitada |
| transaction-approved-dlt | Dead Letter Queue |
| transaction-rejected-dlt | Dead Letter Queue |

---

# 🛡 Idempotência

O sistema implementa idempotência para evitar o processamento duplicado de mensagens.

Tabela:

```
processed_events
```

Fluxo:

```
Mensagem recebida

↓

Já foi processada?

↓

Sim

↓

Ignora

↓

Não

↓

Processa

↓

Salva processed_event
```

---

# 🔁 Retry

Caso ocorra alguma falha durante o processamento:

```
Erro

↓

Retry

↓

Retry

↓

Retry

↓

DLQ
```

---

# ☠ Dead Letter Queue

Mensagens que não puderem ser processadas após todas as tentativas são enviadas para:

```
transaction-approved-dlt
```

ou

```
transaction-rejected-dlt
```

Permitindo futura análise e reprocessamento.

---

# 📚 Tecnologias

- Java 21
- Spring Boot 3
- Spring Data JPA
- PostgreSQL
- Apache Kafka
- Maven
- Lombok
- Bean Validation
- Swagger / OpenAPI
- Docker
- Testcontainers
- JUnit 5

---

# 📂 Banco de Dados

Tabela principal:

```
transactions
```

Campos:

| Campo | Tipo |
|--------|------|
| id | UUID |
| clienteId | Long |
| valor | BigDecimal |
| estabelecimento | String |
| status | PENDING / APPROVED / REJECTED |

---

Tabela de idempotência

```
processed_events
```

Campos:

| Campo | Tipo |
|--------|------|
| eventId | UUID |
| processedAt | LocalDateTime |

---

# 🌐 Documentação da API

Após iniciar a aplicação:

```
http://localhost:8080/swagger-ui/index.html
```

---

# ▶ Como Executar

## Clonar

```bash
git clone https://github.com/seuusuario/bank-transaction-system.git
```

---

## PostgreSQL

Criar banco:

```
bank
```

---

## Kafka

Subir utilizando Docker Compose:

```bash
docker compose up -d
```

Criar os tópicos:

```bash
transaction-created

transaction-approved

transaction-rejected

transaction-approved-dlt

transaction-rejected-dlt
```

---

## Executar

Primeiro:

```
transaction-service
```

Depois:

```
fraud-service
```

---

# 🧪 Testando

Criar transação:

```
POST /transactions
```

Resposta:

```json
{
    "id": "...",
    "clienteId": 10,
    "valor": 2500,
    "estabelecimento": "Amazon",
    "status": "PENDING"
}
```

Após processamento:

```
APPROVED
```

ou

```
REJECTED
```

---

# ☁ Arquitetura Preparada para AWS

O projeto foi desenvolvido para suportar implantação em ambiente cloud utilizando:

- Amazon EC2
- Amazon RDS PostgreSQL
- Amazon MSK (Apache Kafka)
- Amazon CloudWatch
- IAM Roles

---

# 📈 Evoluções Futuras

- Notification Service
- Amazon S3
- Amazon SES
- Redis Cache
- Kubernetes
- GitHub Actions
- Prometheus
- Grafana
- OpenTelemetry
- Outbox Pattern
- CQRS

---

# 👨‍💻 Autor

**Matheus Phelipe**

Projeto desenvolvido com foco em demonstrar conhecimentos em:

- Microsserviços
- Arquitetura Orientada a Eventos
- Apache Kafka
- Spring Boot
- Java
- Sistemas Distribuídos
- Processamento Assíncrono
- Boas Práticas de Backend