# PROMPTS.md

## 1. Prompt maestro

> Genera una API Spring Boot 3 con Java 21 para una prueba técnica de gestión de pólizas. Usa arquitectura hexagonal ligera con paquetes domain, application, adapter in/out y config. Implementa endpoints REST, validaciones de negocio, seguridad simple por x-api-key, Swagger, H2 y pruebas unitarias. Mantén el código simple, limpio y compilarle con Maven en Visual Studio Code sobre Windows 11.

## 2. Ejemplo de refactorización por IA

La IA inicialmente propuso mezclar entidades JPA y dominio en la misma clase para ir más rápido. Eso funcionaba, pero ensuciaba la separación de responsabilidades y acoplaba la capa web con persistencia. Se corrigió separando:

- modelo de dominio
- entidades JPA
- puertos
- adaptadores de persistencia
- servicio de aplicación

También se corrigió otra propuesta ineficiente donde el filtro de API Key devolvía HTML por defecto. Se ajustó para responder JSON simple y consistente.

## 3. Generación de pruebas

Se le pidió a la IA un set inicial de pruebas unitarias del servicio para cubrir:

- renovación exitosa
- error al renovar póliza cancelada
- error al agregar riesgo a póliza individual
- cancelación de póliza con cascada de riesgos

Luego se revisaron manualmente los asserts y los dobles de prueba para evitar falsos positivos.
