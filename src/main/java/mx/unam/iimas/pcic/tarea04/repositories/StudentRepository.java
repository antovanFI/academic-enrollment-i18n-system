package mx.unam.iimas.pcic.tarea04.repositories;

import mx.unam.iimas.pcic.tarea04.models.Student;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

/**
 * StudentRepository
 * Repositorio JPA que carga relaciones requeridas para las vistas de estudiante.
 * @version 1.0 27/11/2026
 * @author  Brito Segura Angel
 */
public interface StudentRepository extends JpaRepository<Student, Integer> {

    @EntityGraph(attributePaths = {"country", "subjects", "asignaturas"})
    Optional<Student> findWithDetailsById(Integer id);
}
