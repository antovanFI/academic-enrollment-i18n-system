package mx.unam.iimas.pcic.tarea04.repositories;

import mx.unam.iimas.pcic.tarea04.models.Subject;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * SubjectRepository
 * Repositorio JPA para consultar y persistir materias.
 * @version 1.0 27/11/2026
 * @author  Brito Segura Angel
 */
public interface SubjectRepository extends JpaRepository<Subject, Integer> {
}
