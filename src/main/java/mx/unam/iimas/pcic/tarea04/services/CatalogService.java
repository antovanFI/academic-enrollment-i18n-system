package mx.unam.iimas.pcic.tarea04.services;

import mx.unam.iimas.pcic.tarea04.dtos.AsignaturaFormDto;
import mx.unam.iimas.pcic.tarea04.dtos.CatalogItemDto;

import java.util.List;

/**
 * CatalogService
 * Define consultas de solo lectura para los catálogos de inscripción.
 * @version 1.0 27/11/2026
 * @author  Brito Segura Angel
 */
public interface CatalogService {

    List<CatalogItemDto> findAllCountries();

    List<CatalogItemDto> findAllSubjects();

    List<AsignaturaFormDto> getDefaultAsignaturasForForm();
}
