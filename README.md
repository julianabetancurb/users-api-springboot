# Users API

API REST para gestionar usuarios, roles, perfiles y direcciones. Está construida con Spring Boot y usa una base de datos H2 en memoria.

## Requisitos

- Java 21

## Ejecutar

En Windows:

```powershell
.\mvnw.cmd spring-boot:run
```

En macOS o Linux:

```bash
./mvnw spring-boot:run
```

La aplicación inicia en `http://localhost:8080`. Los datos de H2 se reinician al detenerla.

## Rutas principales

- `/users`
- `/roles`
- `/users/{userId}/profiles`
- `/users/{userId}/profiles/{profileId}/addresses`
- `/actuator/health`
