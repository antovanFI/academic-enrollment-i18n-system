package mx.unam.iimas.pcic.tarea04.repositories;

import mx.unam.iimas.pcic.tarea04.models.Asignatura;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * AsignaturaRepository
 * Repositorio JPA para consultar y persistir asignaturas inscritas.
 * @version 1.0 27/11/2026
 * @author  Brito Segura Angel
 */
public interface AsignaturaRepository extends JpaRepository<Asignatura, Integer> {
}
