# Agent Instructions

## Available skills

- `spring-boot-best-practices`: `.agents/skills/spring-boot-best-practices/SKILL.md` — convenciones para crear o mantener aplicaciones Spring Boot con Java 17, arquitectura en capas y Thymeleaf.

## Skill trigger rules

- Activa `spring-boot-best-practices` cuando el usuario pida crear o migrar un proyecto a Spring Boot o Spring Web monolítico.
- Activa `spring-boot-best-practices` cuando el usuario pida crear, agregar o modificar entidades, DTOs, mappers, repositories, services, controllers o vistas Thymeleaf.

## Implemented web routes

- `GET /` y `GET /enrollment`: muestran el formulario de inscripción.
- `POST /register`: registra la inscripción y redirige a su confirmación.
- `GET /confirmation/{id}`: muestra el resumen del estudiante registrado.
- `GET /asignaturas/{id}/download`: descarga el archivo adjunto de una asignatura.
- `POST /asignaturas/{id}/upload`: carga o reemplaza el archivo y vuelve a la confirmación del estudiante.
- El parámetro `lang` cambia el idioma activo en la sesión (`es`, `en` o `pt_BR`).
