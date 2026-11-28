# Portal de Inscripción Académica (Migración de Spring MVC a Spring Boot)

## Descripción General
Este proyecto consiste en un sistema web de inscripción estudiantil. El desarrollo sigue un flujo de **ingeniería de software asistida por agentes** utilizando **OpenAI Codex CLI**, gobernado mediante reglas arquitectónicas personalizadas (`AGENTS.md` y `SKILL.md`) y trazabilidad atómica en Git por cada prompt ejecutado.

El sistema contempla 4 pilares funcionales principales:
- **Gestión de Inscripciones y Catálogos Dinámicos**: Registro de estudiantes con consulta dinámica de países (`country`) y materias (`subject`) desde MySQL, seguido de una vista de confirmación detallada con navegación de retorno.
- **Tabla Editable de Asignaturas**: Administración interactiva en el formulario de las asignaturas inscritas (nombre, semestre, profesor, créditos y salón) precargadas desde catálogo y editables directamente por el usuario.
- **Gestión Documental por Asignatura (Upload / Download)**: Carga de archivos adjuntos por cada fila de asignatura mediante botones de subida (`↑`) y descarga (`↓`) persistidos en la base de datos.
- **Internacionalización Multi-idioma (i18n)**: Soporte dinámico completo en la interfaz para **Español (`es`)**, **Inglés (`en`)** y **Portugués Brasileño (`pt-BR`)**.

## Arquitectura y Consideraciones Técnicas
1. **Estándar Maven Multi-IDE**: El proyecto adopta la estructura estándar de Apache Maven (`pom.xml`, `src/main/java`, `src/main/resources`), garantizando compatibilidad nativa tanto con **IntelliJ IDEA** como con **Eclipse** (*Import → Existing Maven Projects*).
2. **Gobernanza de Agentes (`AGENTS.md` & Skills)**: Se emplean especificaciones locales en `.agents/skills/` para estandarizar el uso de Java 25, configuración por `application.properties`, DTOs inmutables (`record`), mapeadores explícitos y plantillas semánticas con Thymeleaf.
3. **Seguridad y Control de Versiones**: Mediante `.gitignore` se excluyen credenciales locales de conexión a MySQL, artefactos compilados (`target/`, `out/`) y configuraciones particulares de cada IDE.

## Requisitos y Ejecución Local

* **JDK:** Java 25 (Amazon Corretto / OpenJDK)
* **Gestor de dependencias:** Apache Maven / Maven Wrapper (`./mvnw`)
* **Base de datos:** MySQL Server 8.x (esquema `ai_agents_web`)

Una vez completada la generación del módulo Spring Boot, la aplicación se ejecutará localmente mediante:

```bash
chmod +x mvnw
./mvnw -DskipTests spring-boot:run
```

## Alumno
***Ing. Angel Brito Segura***

## Profesor
M. en C. Gustavo Arturo Marquez Flores

---

### Instituto de Investigaciones en Matemáticas Aplicadas y en Sistemas (IIMAS), UNAM - Semestre 2027-1