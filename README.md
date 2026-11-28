# Portal de Inscripción Académica

## Descripción General
Este proyecto consiste en un sistema web de inscripción estudiantil implementado con Spring Boot y Thymeleaf. El desarrollo sigue un flujo de **ingeniería de software asistida por agentes** utilizando **OpenAI Codex CLI**, gobernado mediante reglas arquitectónicas personalizadas (`AGENTS.md` y el skill `spring-boot-best-practices`).

El sistema contempla 4 pilares funcionales principales:
- **Gestión de Inscripciones y Catálogos Dinámicos**: Registro de estudiantes con consulta dinámica de países (`country`) y materias (`subject`) desde MySQL, seguido de una vista de confirmación detallada con navegación de retorno.
- **Tabla Editable de Asignaturas**: Administración interactiva en el formulario de las asignaturas inscritas (nombre, semestre, profesor, créditos y salón) precargadas desde catálogo y editables directamente por el usuario.
- **Gestión Documental por Asignatura (Upload / Download)**: Carga de archivos adjuntos por cada fila de asignatura mediante botones de subida (`↑`) y descarga (`↓`) persistidos en la base de datos.
- **Internacionalización Multi-idioma (i18n)**: Soporte dinámico en la interfaz para **Español (`es`)**, **Inglés (`en`)** y **Portugués Brasileño (`pt_BR`)**.

## Arquitectura y Consideraciones Técnicas
1. **Estándar Maven Multi-IDE**: El proyecto adopta la estructura estándar de Apache Maven (`pom.xml`, `src/main/java`, `src/main/resources`), garantizando compatibilidad nativa tanto con **IntelliJ IDEA** como con **Eclipse** (*Import → Existing Maven Projects*).
2. **Plataforma**: El proyecto usa **Java 17 (17.0.21)**, **Spring Boot 3.4.5**, Maven con empaquetado `jar` y el paquete base `mx.unam.iimas.pcic.tarea04`.
3. **Arquitectura por capas**: La aplicación organiza configuración, controladores, DTOs, mapeadores, entidades, repositorios y servicios en paquetes separados. Usa `application.properties`, persistencia JPA con MySQL y plantillas Thymeleaf.
4. **Gobernanza de Agentes (`AGENTS.md` & Skills)**: Se emplean especificaciones locales en `.agents/skills/` para estandarizar la arquitectura, los archivos de configuración, los DTOs inmutables (`record`), los mapeadores explícitos y las plantillas semánticas.
5. **Seguridad y Control de Versiones**: Mediante `.gitignore` se excluyen credenciales locales de conexión a MySQL, artefactos compilados (`target/`, `out/`) y configuraciones particulares de cada IDE.

## Estructura del Proyecto

```text
src/main/java/mx/unam/iimas/pcic/tarea04/
├── config/          # Internacionalización y configuración web
├── controllers/     # Inscripción, confirmación, archivos y manejo de errores
├── dtos/            # DTOs de lectura, formularios y descargas
├── mappers/         # Conversión explícita entre entidades y DTOs
├── models/          # Entidades JPA
├── repositories/    # Acceso a datos con Spring Data JPA
└── services/        # Lógica de negocio e implementaciones

src/main/resources/
├── i18n/             # Mensajes es, en y pt_BR
└── templates/        # Vistas Thymeleaf, layouts y fragmentos

legacy-tarea03/       # Respaldo histórico del proyecto Spring MVC anterior
```

## Rutas y Endpoints Principales

| Método | Ruta | Función |
|---|---|---|
| `GET` | `/` | Muestra el formulario de inscripción. |
| `GET` | `/enrollment` | Muestra el formulario de inscripción. |
| `POST` | `/register` | Valida y registra al estudiante, y redirige a la confirmación. |
| `GET` | `/confirmation/{id}` | Muestra los datos guardados y las asignaturas inscritas. |
| `GET` | `/asignaturas/{id}/download` | Descarga el archivo adjunto de una asignatura. |
| `POST` | `/asignaturas/{id}/upload` | Carga o reemplaza el archivo adjunto de una asignatura. |
| `GET` | `/actuator/health` | Consulta el estado de salud de la aplicación. |

El parámetro `lang` cambia el idioma de la sesión (`es`, `en` o `pt_BR`).

## Requisitos y Ejecución Local

* **JDK:** Java 17.0.21 (Amazon Corretto / OpenJDK)
* **Gestor de dependencias:** Maven Wrapper (`./mvnw`)
* **Base de datos:** MySQL Server 8.x

1. Carga el esquema para crear la base de datos `ai_agents_web` y sus tablas:

```bash
mysql -u tu_usuario -p < tarea04.sql
```

2. Crea `application-local.properties` en la raíz del proyecto. Git ignora este archivo para mantener local la configuración de credenciales:

```properties
spring.datasource.username=tu_usuario
spring.datasource.password=tu_contraseña
```

3. Inicia la aplicación desde una terminal en la raíz del proyecto:

```bash
chmod +x mvnw && ./mvnw -DskipTests spring-boot:run
```

La aplicación queda disponible en `http://localhost:8080`.

Este proyecto se puede abrir tanto en **IntelliJ IDEA** o **Eclipse** desde `File -> Import -> Maven -> Existing Maven Projects`, seleccionar la raíz del proyecto e importar el `pom.xml`. Después ejecutar la aplicación principal desde `Tarea04Application.java`.

## Alumno
***Ing. Angel Brito Segura***

## Profesor
M. en C. Gustavo Arturo Marquez Flores

---

### Instituto de Investigaciones en Matemáticas Aplicadas y en Sistemas (IIMAS), UNAM - Semestre 2027-1
