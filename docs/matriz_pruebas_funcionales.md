# Matriz de pruebas funcionales

Estado general: **preparada para ejecutar en maquina con Docker/Java**.  
En este equipo no se ejecuto runtime porque no estan instalados Java/Maven/Docker.

---

## Convenciones de prueba
- Base URL Gateway: `http://localhost:8080`
- Header obligatorio: `x-api-key: 123456`
- Content-Type JSON cuando aplique.

---

## Casos funcionales principales

### Caso 1 - Listar polizas por filtros
- **Endpoint:** `GET /polizas?tipo=COLECTIVA&estado=ACTIVA`
- **Esperado:** `200 OK` y lista de polizas colectivas activas.
- **Criterio:** cada item debe traer id, tipo, estado, canon y prima.
- **Estado:** pendiente validacion en runtime.

### Caso 2 - Consultar riesgos por poliza
- **Endpoint:** `GET /polizas/{id}/riesgos`
- **Esperado:** `200 OK` y lista de riesgos de esa poliza.
- **Criterio:** si no tiene riesgos, devolver lista vacia.
- **Estado:** pendiente validacion en runtime.

### Caso 3 - Renovar poliza activa
- **Endpoint:** `POST /polizas/{id}/renovar`
- **Esperado:** `200 OK`, estado `RENOVADA`, canon/prima ajustados por IPC.
- **Criterio:** valores deben cambiar acorde a formula definida.
- **Estado:** pendiente validacion en runtime.

### Caso 4 - Intentar renovar poliza cancelada
- **Endpoint:** `POST /polizas/{id}/renovar`
- **Esperado:** `409 CONFLICT` o error de negocio equivalente.
- **Criterio:** no debe modificar datos.
- **Estado:** pendiente validacion en runtime.

### Caso 5 - Agregar riesgo a poliza colectiva
- **Endpoint:** `POST /polizas/{id}/riesgos`
- **Body ejemplo:** `{"descripcion":"Riesgo de mora"}`
- **Esperado:** `200/201` con riesgo en estado activo.
- **Estado:** pendiente validacion en runtime.

### Caso 6 - Agregar segundo riesgo a poliza individual
- **Endpoint:** `POST /polizas/{id}/riesgos`
- **Esperado:** error de negocio (`409` recomendado).
- **Criterio:** regla "individual solo 1 riesgo activo".
- **Estado:** pendiente validacion en runtime.

### Caso 7 - Cancelar riesgo
- **Endpoint:** `POST /riesgos/{id}/cancelar`
- **Esperado:** `200 OK`, riesgo en estado `CANCELADO`.
- **Estado:** pendiente validacion en runtime.

### Caso 8 - Cancelar poliza y validar cascada por evento
- **Endpoint principal:** `POST /polizas/{id}/cancelar`
- **Esperado:** poliza cancelada.
- **Verificacion adicional:** riesgos asociados quedan cancelados (procesado asincrono por Kafka).
- **Estado:** pendiente validacion en runtime.

### Caso 9 - Integracion con core-mock
- **Endpoint:** `POST /core-mock/evento`
- **Esperado:** `200 OK` y log indicando recepcion del evento.
- **Estado:** pendiente validacion en runtime.

### Caso 10 - Seguridad por API Key
- **Prueba A:** sin header -> `401`
- **Prueba B:** header incorrecto -> `401`
- **Prueba C:** header correcto -> permite acceso
- **Estado:** pendiente validacion en runtime.

---

## Casos tecnicos de salud

### Caso 11 - Health del gateway
- **Endpoint:** `GET /actuator/health`
- **Esperado:** `200 OK` con estado `UP`.
- **Estado:** pendiente validacion en runtime.

### Caso 12 - Logs de eventos
- **Esperado:** al renovar/cancelar poliza se ven logs en:
  - `policy-service` (publicacion evento + envio core-mock)
  - `risk-service` (consumo evento cancelacion)
  - `notification-service` (notificacion simulada)
- **Estado:** pendiente validacion en runtime.

---

## Resultado esperado de la corrida completa
- Se ejecuta smoke test de extremo a extremo sin errores bloqueantes.
- Reglas de negocio obligatorias validadas.
- Seguridad y core-mock validados.
- Evidencia de logs de EDA en Kafka.
