# Mi plan de trabajo por fases

## 1) Objetivo que me plantee
Voy a construir una plataforma de gestion de polizas usando `Java 17 + Spring Boot + MySQL`, con estos focos:
- Gestion de polizas individuales y colectivas.
- Gestion de riesgos asociados.
- Renovacion y cancelacion con reglas de negocio reales.
- Integracion con CORE (por ahora con `core-mock`).
- Eventos para notificaciones.
- Base tecnica para operar 24/7 con buena observabilidad.

---

## 2) Arquitectura que elegi y por que
Elegi esta combinacion:
- `Microservicios + API Gateway`
- `Hexagonal (Ports & Adapters)`
- `EDA con Kafka`

### Por que esta mezcla me parece buena para este reto
- Con microservicios separo responsabilidades y no mezclo todo en una sola app.
- Con hexagonal dejo el negocio aislado de infraestructura (DB, Kafka, REST).
- Con EDA puedo disparar procesos asincronos sin acoplar todo por llamadas directas.

---

## 3) Alcance funcional que cubri (MVP)
Endpoints:
- `GET /polizas`
- `GET /polizas/{id}/riesgos`
- `POST /polizas/{id}/renovar`
- `POST /polizas/{id}/cancelar`
- `POST /polizas/{id}/riesgos`
- `POST /riesgos/{id}/cancelar`
- `POST /core-mock/evento`

Reglas de negocio:
- Una poliza individual solo puede tener un riesgo activo.
- Una poliza cancelada no se puede renovar.
- Al cancelar una poliza se cancelan riesgos asociados (por evento).
- Para agregar riesgo valido tipo y estado de poliza.
- Seguridad minima con `x-api-key: 123456`.

---

## 4) Estado real en este momento
### Ya quedo implementado
- Estructura multi-modulo Maven.
- Servicios: `policy-service`, `risk-service`, `notification-service`, `core-mock-service`, `api-gateway`.
- Contrato de eventos compartido (`shared-events`).
- Seguridad basica por API key.
- Integracion con `core-mock/evento`.
- Dockerfiles y `docker-compose.yml`.
- Documentacion tecnica base.

### Lo que queda pendiente de validacion en runtime
- Ejecutar build y pruebas de punta a punta en una maquina con Java/Docker instalados.
- Ajustar detalles finales que aparezcan solo en ejecucion real (si salen).

> Nota: en esta maquina no hay Java/Maven/Docker instalados, por eso deje todo preparado pero no corrido aqui.

---

## 5) Fases que seguire para cierre completo

## Fase 0 - Cerrar alcance y criterios
**Objetivo:** dejar claro que entra y que no entra para la entrega.

**Acciones**
- Revisar checklist contra `requerimientos.md`.
- Confirmar entregables por modulo.

**Salida**
- Checklist de cumplimiento final.

---

## Fase 1 - Estructura y entorno
**Objetivo:** garantizar que el proyecto sea reproducible.

**Acciones**
- Mantener parent Maven y modulos.
- Mantener variables de entorno por servicio.
- Mantener arranque por Docker Compose.

**Salida**
- Proyecto listo para levantar en otra maquina.

---

## Fase 2 - Dominio y persistencia
**Objetivo:** que las entidades y reglas base esten consistentes.

**Acciones**
- Validar `Poliza` y `Riesgo`.
- Validar estados y transiciones.
- Revisar mapeos JPA y consultas base.

**Salida**
- Modelo estable para las APIs del reto.

---

## Fase 3 - Endpoints y reglas
**Objetivo:** asegurar que cada endpoint cumpla lo pedido.

**Acciones**
- Revisar cada endpoint y respuesta esperada.
- Validar reglas criticas (individual/colectiva, renovacion, cancelacion).

**Salida**
- Flujo funcional listo para smoke test.

---

## Fase 4 - Seguridad y core-mock
**Objetivo:** cumplir requerimiento de seguridad e integracion obligatoria.

**Acciones**
- Validar filtro de `x-api-key`.
- Verificar que cambios de estado intenten envio al `core-mock`.

**Salida**
- Evidencia por logs y respuestas HTTP.

---

## Fase 5 - Pruebas y calidad
**Objetivo:** bajar riesgo de error en demo tecnica.

**Acciones**
- Ejecutar pruebas unitarias.
- Ejecutar smoke test funcional.
- Registrar casos exitosos y casos de error esperados.

**Salida**
- Matriz de pruebas funcionales.

---

## Fase 6 - Documentacion final y entrega
**Objetivo:** dejar todo entendible para evaluacion y mantenimiento.

**Acciones**
- Mejorar README.
- Entregar guia paso a paso de instalacion/ejecucion.
- Entregar respuestas modulos 3, 4 y 5.

**Salida**
- Paquete documental completo.

---

## 6) Riesgos que tengo mapeados
- Falta de runtime local en este equipo (mitigado con Docker para otra maquina).
- Integraciones externas pueden variar por red/puertos.
- Ajustes de version de imagen Docker en ambiente de prueba.

---

## 7) Definicion de terminado (DoD personal)
Para mi esto queda "terminado" cuando:
- Todos los endpoints del modulo practico responden bien.
- Reglas de negocio obligatorias pasan pruebas.
- Seguridad minima funciona.
- `core-mock/evento` registra intentos de integracion.
- Existe guia paso a paso para correr en otra maquina.
- Quedan respondidos los modulos 3, 4 y 5 con sustento tecnico.

---

## 8) Mejoras/modificaciones futuras (mi backlog)
### Mejoras tecnicas
- Agregar pruebas de integracion mas amplias.
- Implementar trazabilidad con correlation-id en todos los servicios.
- Agregar versionamiento formal de API (`/api/v1`).

### Mejoras de negocio
- Parametrizar reglas de IPC por periodo.
- Agregar mas eventos de negocio (creacion, actualizacion).
- Definir plan de migracion de `core-mock` a URL real de CORE.

