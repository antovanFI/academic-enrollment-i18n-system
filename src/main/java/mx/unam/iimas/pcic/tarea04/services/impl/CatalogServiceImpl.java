package mx.unam.iimas.pcic.tarea04.services.impl;

import mx.unam.iimas.pcic.tarea04.dtos.AsignaturaFormDto;
import mx.unam.iimas.pcic.tarea04.dtos.CatalogItemDto;
import mx.unam.iimas.pcic.tarea04.mappers.AsignaturaMapper;
import mx.unam.iimas.pcic.tarea04.models.CatalogoAsignatura;
import mx.unam.iimas.pcic.tarea04.models.Country;
import mx.unam.iimas.pcic.tarea04.models.Subject;
import mx.unam.iimas.pcic.tarea04.repositories.CatalogoAsignaturaRepository;
import mx.unam.iimas.pcic.tarea04.repositories.CountryRepository;
import mx.unam.iimas.pcic.tarea04.repositories.SubjectRepository;
import mx.unam.iimas.pcic.tarea04.services.CatalogService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

/**
 * CatalogServiceImpl
 * Implementa las consultas de países, materias y asignaturas precargadas.
 * @version 1.0 27/11/2026
 * @author  Brito Segura Angel
 */
@Service
@Transactional(readOnly = true)
public class CatalogServiceImpl implements CatalogService {

    private final CountryRepository countryRepository;
    private final SubjectRepository subjectRepository;
    private final CatalogoAsignaturaRepository catalogoAsignaturaRepository;
    private final AsignaturaMapper asignaturaMapper;

    public CatalogServiceImpl(
            CountryRepository countryRepository,
            SubjectRepository subjectRepository,
            CatalogoAsignaturaRepository catalogoAsignaturaRepository,
            AsignaturaMapper asignaturaMapper) {
        this.countryRepository = countryRepository;
        this.subjectRepository = subjectRepository;
        this.catalogoAsignaturaRepository = catalogoAsignaturaRepository;
        this.asignaturaMapper = asignaturaMapper;
    }

    @Override
    public List<CatalogItemDto> findAllCountries() {
        return countryRepository.findAll().stream()
                .map(country -> new CatalogItemDto(country.getId(), country.getName()))
                .collect(Collectors.toList());
    }

    @Override
    public List<CatalogItemDto> findAllSubjects() {
        return subjectRepository.findAll().stream()
                .map(subject -> new CatalogItemDto(subject.getId(), subject.getName()))
                .collect(Collectors.toList());
    }

    @Override
    public List<AsignaturaFormDto> getDefaultAsignaturasForForm() {
        return catalogoAsignaturaRepository.findAll().stream()
                .map(asignaturaMapper::toFormDto)
                .collect(Collectors.toList());
    }
}
