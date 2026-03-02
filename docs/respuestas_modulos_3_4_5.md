# Respuestas modulos 3, 4 y 5
---

## Modulo 3 - Optimizacion de consulta SQL (orders/customers)

Consulta:
```sql
SELECT
  o.order_id,
  o.order_date,
  c.customer_name,
  o.total_amount
FROM orders o
JOIN customers c ON o.customer_id = c.customer_id
WHERE c.country = 'México';
```

### Estrategia 1: Indices correctos y en el orden correcto
Yo empezaria por indices porque normalmente es el cuello de botella principal:
- En `customers(country, customer_id)` para filtrar primero por pais y luego unir por customer.
- En `orders(customer_id, order_date)` para ayudar al join y a consultas por fecha.

Justificacion:
- Si primero reduzco `customers` por `country`, el join trabaja con menos filas.
- En tablas de millones de registros, evitar full scan casi siempre da una mejora fuerte.

### Estrategia 2: Cubrir columnas consultadas (covering index parcial)
Si el motor y la carga lo justifican, agregaria un indice que ayude a evitar lecturas extra:
- En `orders(customer_id, order_date, total_amount, order_id)` (o al menos parte de esas columnas).

Justificacion:
- Cuando el indice cubre varias columnas del `SELECT`, la consulta reduce accesos a tabla.
- Hay que medir porque indices muy grandes tambien impactan inserciones/updates.

### Estrategia 3: Particionado de `orders` por fecha
Con 10M registros, el particionado por rango de fecha puede ayudar bastante:
- Particionar mensual o trimestral segun volumen.

Justificacion:
- Muchos reportes consultan periodos concretos; el optimizador escanea menos particiones.
- Ayuda tambien en mantenimiento (archivado/purga por periodos).

### Estrategia 4: Materializacion o cache para consultas frecuentes
Si la consulta se ejecuta muchisimo, evaluaria:
- Vista materializada (si motor lo permite) o tabla resumen por pais.
- Cache en capa de aplicacion con expiracion corta.

Justificacion:
- Menos carga repetitiva sobre tablas calientes.
- Mejora latencia para lectura frecuente sin afectar tanto transaccionalidad.

### Estrategia 5: Ver plan de ejecucion y estadisticas
No me quedaria solo en teoria:
- Revisar `EXPLAIN` antes/despues.
- Actualizar estadisticas del optimizador.
- Medir tiempos y rows examined.

Justificacion:
- Sin medicion se puede "optimizar mal".
- El plan real manda, no solo lo que uno espera.

---

## Modulo 4 - Git/GitHub (traer un cambio puntual de main a feature)

Caso: estoy en `feature/new-login` y necesito traer solo un fix de seguridad de `main`.

### Estrategia que usaria: `git cherry-pick`
Pasos:
1. Identifico el commit exacto del fix en `main`.
2. Me paso a mi rama `feature/new-login`.
3. Ejecuto `git cherry-pick <hash_del_commit>`.

Por que:
- Me trae un cambio especifico sin mezclar todos los cambios de `main`.
- Es la forma mas limpia cuando necesito urgencia y control fino.
- Evito regresiones por traer cambios no relacionados.

Si hay conflictos:
- Los resuelvo manualmente.
- Corro pruebas.
- Dejo nota en el PR explicando que fue cherry-pick de seguridad.

---

## Modulo 5 - Liderazgo tecnico y gestion

Contexto:
- 8 devs
- 40% deuda tecnica
- 10 incidentes criticos/mes
- presion por funcionalidad en 3 semanas
- poco estandar de code review
- 2 juniors con brecha tecnica

### 1) Mis 5 prioridades en primeras 2 semanas
1. Frenar sangrado operativo: atender incidentes criticos recurrentes (top causas).
2. Acordar calidad minima obligatoria para no seguir metiendo deuda.
3. Definir alcance realista de la funcionalidad de 3 semanas (MVP negociado).
4. Ordenar backlog tecnico con impacto (no todo, solo deuda que evita caidas).
5. Activar mentoring puntual a juniors en tareas de alto aprendizaje y bajo riesgo.

### 2) Como organizaria el equipo para mejorar velocidad/calidad
- Dividiria en 2 frentes:
  - **Frente A (estabilidad):** 3 devs atacando incidentes y deuda de servicios criticos.
  - **Frente B (feature negocio):** 5 devs construyendo MVP comprometido.
- Haria rotacion semanal corta para que no se queme un solo frente.
- Definiria un "responsable tecnico del sprint" para desbloqueos rapidos.
- Daily enfocada en riesgos, no en reporte largo.

### 3) Metricas que implementaria
- Incidentes por semana (y su severidad).
- MTTR (tiempo promedio de recuperacion).
- Lead time de cambios (desde inicio hasta deploy).
- Throughput por sprint (historias cerradas con criterio de calidad).
- Defectos post-produccion por release.
- Cobertura de pruebas en modulos criticos.
- Tasa de PR aprobados con cambios solicitados (calidad de revision).

### 4) Practicas tecnicas obligatorias
- Pull Request obligatorio con minimo 1 revisor.
- Checklist de PR (pruebas, logging, manejo de errores, impacto).
- Convencion de ramas y versionamiento clara.
- Pruebas minimas para servicios criticos.
- Feature flags para cambios sensibles.
- Postmortem corto en incidentes P1/P2.

### 5) Como gestionaria presion del negocio sin bajar calidad
- Negociaria alcance, no calidad.
- Presentaria 2 escenarios con fecha:
  - MVP seguro (menos funcionalidad, mas estable).
  - Alcance ampliado (mas tiempo o mas riesgo explicitado).
- Haria visible riesgo tecnico en lenguaje de negocio (caidas, retrabajo, reputacion).
- Entregaria valor incremental semanal para mantener confianza.

Mi criterio: prefiero entregar un MVP estable en 3 semanas que una version mas grande pero fragil.
