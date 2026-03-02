# Guia final: ejecutar, montar y correr paso a paso

Esta guia esta pensada para correr rapido en una maquina de prueba que si tenga Docker y/o Java.

---

## Escenario recomendado (Docker)

## 1) Prerrequisitos
- Windows/Linux/Mac con Docker Desktop instalado.
- Docker Engine corriendo.
- Puertos libres: `8080`, `8081`, `8082`, `8083`, `8084`, `3306`, `9092`.

Validacion rapida:
- `docker --version`
- `docker compose version`

---

## 2) Abrir proyecto
1. Abrir terminal en la carpeta:
   - `micro_servicios`
2. Confirmar archivos base:
   - `pom.xml`
   - `docker-compose.yml`
   - `README.md`

---

## 3) Construir imagenes
Comando:
- `docker compose build`

Que esperar:
- Descarga de imagenes base.
- Build de cada microservicio.
- Sin errores de compilacion Maven dentro de contenedores.

Si falla:
- Revisar conexion a internet.
- Revisar espacio en disco.
- Volver a intentar build.

---

## 4) Levantar todo el stack
Comando:
- `docker compose up -d`

Que levanta:
- `mysql`
- `kafka`
- `core-mock-service`
- `policy-service`
- `risk-service`
- `notification-service`
- `api-gateway`

Validar contenedores:
- `docker compose ps`

---

## 5) Validar salud
1. Gateway:
   - `GET http://localhost:8080/actuator/health`
2. Si esta en `UP`, continuar pruebas funcionales.

Si no responde:
- Ver logs:
  - `docker compose logs -f api-gateway`
  - `docker compose logs -f policy-service`
  - `docker compose logs -f risk-service`

---

## 6) Probar funcionalidad manual (minimo)

Header para todas:
- `x-api-key: 123456`

Pruebas sugeridas:
1. `GET /polizas`
2. `POST /polizas/{id}/riesgos`
3. `GET /polizas/{id}/riesgos`
4. `POST /polizas/{id}/renovar`
5. `POST /polizas/{id}/cancelar`
6. `POST /riesgos/{id}/cancelar`

Base URL:
- `http://localhost:8080`

---

## 7) Probar funcionalidad automatica (smoke test)
En PowerShell:
- `powershell -ExecutionPolicy Bypass -File .\scripts\smoke-test.ps1`

Que valida:
- Flujo principal de negocio.
- Rutas por gateway.
- Reglas basicas.

---

## 8) Verificar EDA y core-mock en logs
Comandos:
- `docker compose logs -f policy-service`
- `docker compose logs -f risk-service`
- `docker compose logs -f notification-service`
- `docker compose logs -f core-mock-service`

Buscar evidencia de:
- Publicacion de eventos de poliza.
- Consumo de evento de cancelacion.
- Notificacion simulada.
- Recepcion de `/core-mock/evento`.

---

## 9) Apagar ambiente
Comando:
- `docker compose down`

Si quieres limpiar volumenes:
- `docker compose down -v`

---

## Escenario alterno (sin Docker)

Usar solo si ya tienes todo instalado:
- JDK 17
- Maven 3.9+
- MySQL 8
- Kafka 3.x

Pasos:
1. Crear BD `polizas_db` en MySQL.
2. Levantar Kafka local.
3. Empaquetar:
   - `mvn clean package`
4. Levantar cada modulo en terminal independiente:
   - `mvn -pl core-mock-service spring-boot:run`
   - `mvn -pl policy-service spring-boot:run`
   - `mvn -pl risk-service spring-boot:run`
   - `mvn -pl notification-service spring-boot:run`
   - `mvn -pl api-gateway spring-boot:run`
5. Probar endpoints por gateway igual que en Docker.

---

## Troubleshooting rapido

### Error de puerto ocupado
- Cambiar puertos en `application.yml` o liberar puerto en SO.

### Kafka no conecta
- Revisar `KAFKA_BOOTSTRAP_SERVERS`.
- Revisar que contenedor `kafka` este `Up`.

### MySQL no conecta
- Revisar usuario/password/url.
- Esperar healthcheck de MySQL antes de levantar servicios.

### API key rechazada
- Confirmar header exacto: `x-api-key: 123456`.

---

## Checklist final de demo
- Stack levantado sin errores.
- `health` del gateway en `UP`.
- Endpoints principales respondiendo.
- Reglas de negocio verificadas.
- Logs de EDA y core-mock visibles.
