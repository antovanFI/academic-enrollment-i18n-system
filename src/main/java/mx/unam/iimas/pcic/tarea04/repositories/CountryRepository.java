package mx.unam.iimas.pcic.tarea04.repositories;

import mx.unam.iimas.pcic.tarea04.models.Country;
import org.springframework.data.jpa.repository.JpaRepository;

/**
 * CountryRepository
 * Repositorio JPA para consultar y persistir países.
 * @version 1.0 27/11/2026
 * @author  Brito Segura Angel
 */
public interface CountryRepository extends JpaRepository<Country, Integer> {
}
