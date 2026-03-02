# Arquitectura del Proyecto

## Decision principal
Se adopta la combinacion:
- Microservicios + API Gateway
- Hexagonal (Ports & Adapters)
- EDA con Kafka

## Mapa de servicios
- `api-gateway` (puerto 8080): entrada unica.
- `policy-service` (puerto 8081): ciclo de vida de polizas.
- `risk-service` (puerto 8082): riesgos por poliza.
- `core-mock-service` (puerto 8083): simulador de CORE legado.
- `notification-service` (puerto 8084): consumidor de eventos para notificaciones.

## Definicion de EDA en este proyecto
EDA (Event-Driven Architecture) es un estilo donde los servicios reaccionan a eventos de negocio en lugar de acoplarse por llamadas sincronas para todo.

En este caso:
1. `policy-service` publica evento en `policy-events` cuando una poliza se renueva o cancela.
2. `risk-service` consume `POLICY_CANCELLED` y cancela riesgos relacionados.
3. `notification-service` consume eventos para generar notificaciones.

Resultado:
- Menor acoplamiento entre microservicios.
- Mejor tolerancia a fallos en procesos asincronos.
- Facilidad para agregar nuevos consumidores de eventos en el futuro.

## Estructura hexagonal
Cada servicio sigue:
- `domain`: reglas de negocio puras.
- `application`: casos de uso y puertos.
- `infrastructure/adapters/in`: entradas (REST, Kafka consumer).
- `infrastructure/adapters/out`: salidas (JPA, Kafka producer, clientes REST).
