package mx.unam.iimas.pcic.tarea04.repositories;

import mx.unam.iimas.pcic.tarea04.models.CatalogoAsignatura;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * CatalogoAsignaturaRepository
 * Repositorio JPA para consultar y persistir el catálogo de asignaturas.
 * @version 1.0 27/11/2026
 * @author  Brito Segura Angel
 */
public interface CatalogoAsignaturaRepository extends JpaRepository<CatalogoAsignatura, Integer> {
}
