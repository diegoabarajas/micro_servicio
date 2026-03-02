# Plataforma de Gestion de Polizas - Java 17 + Spring Boot + MySQL

Proyecto multi-modulo Maven con arquitectura:
- Microservicios + API Gateway
- Hexagonal (Ports & Adapters)
- EDA (Event-Driven Architecture) con Kafka

---

## 1. Arquitectura seleccionada y por que

### Microservicios + API Gateway
Se eligio para separar responsabilidades por dominio y poder escalar servicios de forma independiente.
- `api-gateway`: punto unico de entrada para clientes.
- `policy-service`: gestion de polizas.
- `risk-service`: gestion de riesgos.
- `core-mock-service`: simulacion de integracion con CORE legado.
- `notification-service`: notificaciones por eventos.

### Hexagonal (Ports & Adapters)
Se eligio para desacoplar negocio de infraestructura.
- El core de negocio no depende de framework ni de detalles externos.
- Permite cambiar conectores (MySQL, Kafka, REST a CORE) con bajo impacto.

### EDA (Event-Driven Architecture)
Se eligio como tercera arquitectura por simplicidad y valor en este caso:
- Cuando `policy-service` renueva o cancela una poliza, publica un evento en Kafka.
- `risk-service` consume eventos de cancelacion y aplica cancelacion en cascada.
- `notification-service` consume eventos para simular correo/SMS.

Beneficio: bajo acoplamiento entre servicios y mejor resiliencia en procesos asincronos.

---

## 2. Estructura del proyecto y ubicaciones exactas

### Raiz
- `pom.xml`: parent Maven y definicion de modulos.
- `docker-compose.yml`: levanta infraestructura y microservicios.
- `plan_trabajo.md`: plan por fases.

### Modulo compartido de eventos
- `shared-events/src/main/java/com/empresa/polizas/events`
  - **Empieza aqui el contrato EDA**: `PolicyEvent`, `PolicyEventType`.
  - **Termina aqui**: definicion comun de eventos para productor/consumidores.

### Servicio de polizas
- `policy-service/src/main/java/com/empresa/polizas/policy/domain`
  - **Core de negocio**: entidad `Policy`, reglas de renovacion/cancelacion.
- `policy-service/src/main/java/com/empresa/polizas/policy/application`
  - Casos de uso y puertos del dominio.
- `policy-service/src/main/java/com/empresa/polizas/policy/infrastructure/adapters/in`
  - **Conector de entrada HTTP**: controladores REST.
- `policy-service/src/main/java/com/empresa/polizas/policy/infrastructure/adapters/out/persistence`
  - **Conector MySQL**: repositorios JPA y entidades.
- `policy-service/src/main/java/com/empresa/polizas/policy/infrastructure/adapters/out/events`
  - **Conector Kafka productor**: publica eventos de poliza.
- `policy-service/src/main/java/com/empresa/polizas/policy/infrastructure/adapters/out/core`
  - **Conector CORE mock**: cliente REST a `/core-mock/evento`.

### Servicio de riesgos
- `risk-service/src/main/java/com/empresa/polizas/risk/domain`
  - **Core de negocio**: entidad `Risk`, reglas de estado.
- `risk-service/src/main/java/com/empresa/polizas/risk/application`
  - Casos de uso y puertos.
- `risk-service/src/main/java/com/empresa/polizas/risk/infrastructure/adapters/in/web`
  - **Conector HTTP**: endpoints de riesgos.
- `risk-service/src/main/java/com/empresa/polizas/risk/infrastructure/adapters/in/events`
  - **Conector Kafka consumidor**: procesa eventos de polizas.
- `risk-service/src/main/java/com/empresa/polizas/risk/infrastructure/adapters/out/policy`
  - **Conector REST saliente**: consulta datos de poliza.
- `risk-service/src/main/java/com/empresa/polizas/risk/infrastructure/adapters/out/persistence`
  - **Conector MySQL**.

### Servicio de notificaciones
- `notification-service/src/main/java/com/empresa/polizas/notification/infrastructure/events`
  - **Conector Kafka consumidor** que registra notificaciones simuladas.

### Servicio CORE mock
- `core-mock-service/src/main/java/com/empresa/polizas/coremock/web`
  - Endpoint `POST /core-mock/evento` para registrar intentos de envio al CORE.

### API Gateway
- `api-gateway/src/main/resources/application.yml`
  - Rutas unificadas de entrada.

---

## 3. Endpoints funcionales (via Gateway, puerto 8080)

- `GET /polizas?tipo=COLECTIVA&estado=ACTIVA`
- `GET /polizas/{id}/riesgos`
- `POST /polizas/{id}/renovar`
- `POST /polizas/{id}/cancelar`
- `POST /polizas/{id}/riesgos`
- `POST /riesgos/{id}/cancelar`
- `POST /core-mock/evento`

Header obligatorio para endpoints de negocio:
- `x-api-key: 123456`

---

## 4. Reglas de negocio implementadas

- Una poliza individual solo puede tener 1 riesgo activo.
- No se puede renovar una poliza cancelada.
- Cancelar una poliza dispara evento para cancelar todos sus riesgos.
- Agregar riesgo valida tipo/estado de la poliza.
- Cada cambio de estado relevante intenta notificar a CORE mock.

---

## 5. Ejecucion recomendada (otra maquina con Docker)

Requisitos en la maquina de pruebas:
- Docker Desktop instalado y levantado.

Pasos:
1. Abrir terminal en `micro_servicios`.
2. Ejecutar:
   - `docker compose build`
   - `docker compose up -d`
3. Validar health:
   - `http://localhost:8080/actuator/health` (gateway)
4. Probar endpoint:
   - `GET http://localhost:8080/polizas` con header `x-api-key: 123456`

Para apagar:
- `docker compose down`

---

## 6. Ejecucion local sin Docker (opcional)

Requisitos:
- JDK 17
- Maven 3.9+
- MySQL 8
- Kafka 3.x

Desde `micro_servicios`:
- `mvn clean package`
- Levantar cada servicio con `mvn -pl <modulo> spring-boot:run`

---

## 7. Flujo EDA en este proyecto

1. Cliente llama `POST /polizas/{id}/cancelar`.
2. `policy-service` cambia estado y publica `POLICY_CANCELLED` en Kafka.
3. `risk-service` consume evento y cancela riesgos de esa poliza.
4. `notification-service` consume evento y registra notificacion.
5. `policy-service` ademas invoca `/core-mock/evento`.

---

## 8. Notas importantes para la prueba tecnica

- El codigo queda preparado para compilar y correr en una maquina con Docker.
- Se recomienda validar primero con `docker compose up` y luego ejecutar pruebas funcionales.

---

## 9. Documentos de apoyo de la entrega

- `plan_trabajo.md` (plan por fases en estilo personal).
- `docs/arquitectura.md` (explicacion de arquitectura y ubicaciones).
- `docs/respuestas_modulos_3_4_5.md` (respuestas tecnicas faltantes).
- `docs/matriz_pruebas_funcionales.md` (casos de prueba funcionales).
- `docs/guia_ejecucion_montaje_paso_a_paso.md` (guia final de instalacion y corrida).
