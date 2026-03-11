# Inicio rápido en VS Code (30 segundos)

1. Descomprime el .zip.
2. Abre la carpeta `polizas-api-premium` en Visual Studio Code.
3. Abre una terminal en VS Code.
4. Ejecuta en Windows:
   ```bat
   .\mvnw.cmd spring-boot:run
   ```
5. Abre Swagger:
   ```
   http://localhost:8080/swagger-ui/index.html
   ```
6. Usa el header obligatorio:
   ```
   x-api-key: 123456
   ```

> Esta versión incluye **Maven Wrapper**, por lo que no necesitas instalar Maven globalmente. Solo Java 21.

---

# API de Gestión de Pólizas

Implementación de la **Prueba Técnica Práctica – Módulo 2** con **Java 21 + Spring Boot + Swagger/OpenAPI**, usando una separación tipo **arquitectura hexagonal ligera** para sumar puntos de diseño.

## Qué resuelve

Del documento de la prueba se implementaron estos endpoints y reglas:

- `GET /polizas` listar por `tipo` y `estado`
- `GET /polizas/{id}/riesgos`
- `POST /polizas/{id}/renovar` → incrementa canon y prima por IPC, estado `RENOVADA`
- `POST /polizas/{id}/cancelar` → cancela póliza y todos sus riesgos
- `POST /polizas/{id}/riesgos` → solo si la póliza es `COLECTIVA`
- `POST /riesgos/{id}/cancelar`
- `POST /core-mock/evento` → registra en logs el intento de envío al CORE
- seguridad mínima con header `x-api-key: 123456`

Estas exigencias están definidas explícitamente en la prueba. fileciteturn1file2L1-L31 fileciteturn1file3L1-L25

## Stack

- Java 21
- Spring Boot 3.3.x
- Spring Web
- Spring Data JPA
- H2 en memoria
- Swagger / OpenAPI
- JUnit 5

## Estructura

```text
src/main/java/com/acme/polizas
├── adapter
│   ├── in/web
│   └── out
├── application
│   ├── port/in
│   ├── port/out
│   └── service
├── config
├── domain
│   ├── exception
│   └── model
└── PolizasApiApplication.java
```

## Cómo ejecutar en Windows 11 con Visual Studio Code

### 1. Requisitos

- JDK 21
- Maven 3.9+
- Visual Studio Code
- Extension Pack for Java
- Spring Boot Extension Pack (opcional, recomendado)

### 2. Abrir proyecto

```bash
code .
```

### 3. Compilar

```bash
mvn clean install
```

### 4. Ejecutar

```bash
mvn spring-boot:run
```

## Swagger

- `http://localhost:8080/swagger-ui.html`
- `http://localhost:8080/swagger-ui/index.html`

## H2 Console

- `http://localhost:8080/h2-console`
- JDBC URL: `jdbc:h2:mem:polizasdb`
- user: `sa`
- password: vacío

## Header obligatorio

Todos los endpoints requieren:

```http
x-api-key: 123456
```

## Ejemplos de consumo

### Listar pólizas activas colectivas

```bash
curl -X GET "http://localhost:8080/polizas?tipo=COLECTIVA&estado=ACTIVA" \
  -H "x-api-key: 123456"
```

### Consultar riesgos

```bash
curl -X GET "http://localhost:8080/polizas/1/riesgos" \
  -H "x-api-key: 123456"
```

### Renovar una póliza con IPC del 9%

```bash
curl -X POST "http://localhost:8080/polizas/1/renovar?ipc=0.09" \
  -H "x-api-key: 123456"
```

### Cancelar póliza

```bash
curl -X POST "http://localhost:8080/polizas/1/cancelar" \
  -H "x-api-key: 123456"
```

### Agregar riesgo a póliza colectiva

```bash
curl -X POST "http://localhost:8080/polizas/1/riesgos" \
  -H "Content-Type: application/json" \
  -H "x-api-key: 123456" \
  -d '{"descripcion":"Riesgo nuevo por mora"}'
```

### Cancelar riesgo

```bash
curl -X POST "http://localhost:8080/riesgos/101/cancelar" \
  -H "x-api-key: 123456"
```

### Mock CORE

```bash
curl -X POST "http://localhost:8080/core-mock/evento" \
  -H "Content-Type: application/json" \
  -H "x-api-key: 123456" \
  -d '{"evento":"ACTUALIZACION","polizaId":555}'
```

## Reglas de negocio implementadas

- una póliza individual solo puede tener 1 riesgo
- no se puede renovar una póliza cancelada
- cancelar una póliza cancela todos sus riesgos
- agregar riesgo exige validar tipo de póliza

Las reglas salen del enunciado de la prueba. fileciteturn1file2L24-L31 fileciteturn1file3L8-L25

## Qué mejoró esta versión

- puertos y adaptadores
- manejo centralizado de errores
- DTOs de entrada y salida
- persistencia H2 para demo funcional
- pruebas unitarias base
- Dockerfile
- documentación de prompts para entrevista
