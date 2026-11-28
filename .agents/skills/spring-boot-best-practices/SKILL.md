---
name: spring-boot-best-practices
description: Genera y mantiene aplicaciones web y APIs en Spring Boot con arquitectura en capas (controllers, services, repositories, models, mappers y dtos), Thymeleaf y buenas prácticas de Java 25.
---

# Spring Boot Best Practices

Aplica estas convenciones al crear o modificar el proyecto Spring Boot y sus componentes. Respeta las decisiones específicas del usuario cuando difieran de valores predeterminados de esta guía.

## Plataforma y estructura

- Usa Java 25.
- Usa Spring Boot 4.0.3 o la versión estable superior disponible en Spring Initializr (`https://start.spring.io`). Si la versión seleccionada cambia, registra la versión en el `pom.xml`.
- Genera un proyecto Maven con `pom.xml`, empaquetado `jar`, compatible con IntelliJ IDEA y Eclipse mediante “Existing Maven Projects”. Incluye Maven Wrapper: `.mvn/`, `mvnw` y `mvnw.cmd`.
- Usa `com.andres.course.codex.springboot` como `groupId`; usa `tarea04` como `artifactId` y `com.andres.course.codex.springboot.tarea04.app` como paquete base.
- Configura la aplicación en `application.properties`, no YAML.
- Incluye y revisa las dependencias necesarias: `spring-boot-starter-web`, `spring-boot-starter-thymeleaf`, `spring-boot-starter-validation`, `spring-boot-starter-data-jpa`, `mysql-connector-j`, `spring-boot-devtools` y `spring-boot-starter-actuator`.

## Capas

Mantén separadas `models` (entidades), `dtos`, `mappers`, `repositories`, `services` y `controllers`.

- **Controllers:** Para una aplicación web monolítica con Spring Web y Thymeleaf, usa `@Controller`, devuelve vistas HTML y prepara sus modelos. Valida entradas con `@Valid` y delega la lógica de negocio a los servicios.
- **Services:** Define siempre una interfaz `*Service` y una implementación `*ServiceImpl`. Encapsula la lógica de negocio, las transacciones y la conversión entre entidades y DTOs.
- **Repositories:** Define interfaces que extiendan `JpaRepository`.
- **DTOs:** Usa `record` de Java, no clases. Excluye campos internos o sensibles, incluidos `created_at` y `updated_at`.
- **Mappers:** Crea clases Mapper explícitas para convertir en ambas direcciones: entity → DTO y DTO → entity.

## Vistas Thymeleaf

Para interfaces web, usa un diseño compartido y reutilizable: `layouts/base.html`, `fragments/header.html` y `fragments/footer.html`. Emplea HTML semántico (`header`, `main`, `footer`) y reutiliza los fragmentos en las vistas.

## Documentación de archivos

- Cada archivo `.java` generado debe incluir antes de la declaración de su clase, interfaz, record o enum un Javadoc con este formato, adaptando el nombre y la descripción:

  ```java
  /**
   * NombreClase
   * Descripción breve de la clase.
   * @version 1.0 27/11/2026
   * @author  Brito Segura Angel
   */
  ```

- Cada `.properties` debe comenzar con estas líneas, completando una descripción breve:

  ```properties
  # @Autor        Angel Brito Segura
  # @Fecha        27/11/2026
  # @Descripción  <Breve descripción del archivo>
  ```

- Cada `.sql` debe comenzar con estas líneas, completando una descripción breve:

  ```sql
  -- @Autor        Angel Brito Segura
  -- @Fecha        27/11/2026
  -- @Descripción  <Breve descripción del script>
  ```

## Ejecución

Cuando sea necesario iniciar la aplicación localmente con Maven, prefiere `./mvnw -DskipTests spring-boot:run`.
