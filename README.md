# Inventory System

Sistema de estoque desenvolvido para a disciplina de Sistemas Operacionais.

## Tecnologias

* Java 21
* Spring Boot
* REST
* GraphQL
* gRPC
* WebSocket
* Docker
* Docker Compose

## Executando com Docker

### Build

```bash
docker build -t inventory-system .
```

### Executar

```bash
docker compose up -d
```

## Portas

| Serviço   | Porta |
| --------- | ----- |
| REST      | 8080  |
| GraphQL   | 8080  |
| WebSocket | 8080  |
| gRPC      | 50051 |

## REST

### Health Check

```bash
curl http://localhost:8080/health
```

### Listar Itens

```bash
curl http://localhost:8080/items
```

### Comprar Item

```bash
curl -X POST http://localhost:8080/purchase \
-H "Content-Type: application/json" \
-d '{
  "item":"1",
  "quantity":4,
  "clientId":"B"
}'
```

### Cancelar Compra

```bash
curl -X POST http://localhost:8080/cancel \
-H "Content-Type: application/json" \
-d '{"item":"1","quantity":1,"clientId":"A"}'
```

## GraphQL

Endpoint:

```text
http://localhost:8080/graphql
```

Exemplo:

```graphql
query {
  items {
    id
    name
    stock
  }
}
```

Mutation:

```graphql
mutation {
  purchase(
    itemId: 1,
    quantity: 1,
    clientId: "cli-01"
  ) {
    success
    remaining
    message
  }
}
```

## gRPC

Serviço:

```text
inventory.InventoryService
```

Métodos:

* ListItems
* GetItem
* Purchase
* Cancel

## WebSocket

Endpoint:

```text
ws://localhost:8080/ws
```

Tópico:

```text
/topic/inventory
```

Eventos enviados:

* stock_update
* purchase
* low_stock

## Concorrência

O estado compartilhado é mantido na classe InventoryService.

A consistência é garantida através de ReentrantLock, evitando condições de corrida durante operações simultâneas de compra e cancelamento.

````bash
(
curl -s -X POST http://localhost:8080/purchase \
-H "Content-Type: application/json" \
-d '{"item":"1","quantity":5,"clientId":"A"}'
) &

(
curl -s -X POST http://localhost:8080/purchase \
-H "Content-Type: application/json" \
-d '{"item":"1","quantity":5,"clientId":"B"}'
) &

wait
````

## Docker Hub

Imagem:

```text
speedowagon/bcc264-tp3:latest
```
