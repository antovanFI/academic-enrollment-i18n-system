package mx.unam.iimas.pcic.tarea04.services.impl;

import mx.unam.iimas.pcic.tarea04.dtos.AsignaturaFormDto;
import mx.unam.iimas.pcic.tarea04.dtos.StudentEnrollmentFormDto;
import mx.unam.iimas.pcic.tarea04.dtos.StudentResponseDto;
import mx.unam.iimas.pcic.tarea04.mappers.AsignaturaMapper;
import mx.unam.iimas.pcic.tarea04.mappers.StudentMapper;
import mx.unam.iimas.pcic.tarea04.models.Country;
import mx.unam.iimas.pcic.tarea04.models.Student;
import mx.unam.iimas.pcic.tarea04.models.Subject;
import mx.unam.iimas.pcic.tarea04.repositories.CountryRepository;
import mx.unam.iimas.pcic.tarea04.repositories.StudentRepository;
import mx.unam.iimas.pcic.tarea04.repositories.SubjectRepository;
import mx.unam.iimas.pcic.tarea04.services.EnrollmentService;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

/**
 * EnrollmentServiceImpl
 * Valida las referencias del formulario, registra la inscripción y prepara su confirmación.
 * @version 1.0 27/11/2026
 * @author  Brito Segura Angel
 */
@Service
public class EnrollmentServiceImpl implements EnrollmentService {

    private final CountryRepository countryRepository;
    private final SubjectRepository subjectRepository;
    private final StudentRepository studentRepository;
    private final StudentMapper studentMapper;
    private final AsignaturaMapper asignaturaMapper;

    public EnrollmentServiceImpl(
            CountryRepository countryRepository,
            SubjectRepository subjectRepository,
            StudentRepository studentRepository,
            StudentMapper studentMapper,
            AsignaturaMapper asignaturaMapper) {
        this.countryRepository = countryRepository;
        this.subjectRepository = subjectRepository;
        this.studentRepository = studentRepository;
        this.studentMapper = studentMapper;
        this.asignaturaMapper = asignaturaMapper;
    }

    @Override
    @Transactional
    public StudentResponseDto registerStudent(StudentEnrollmentFormDto formDto) {
        if (formDto == null) {
            throw new IllegalArgumentException("El formulario de inscripción es obligatorio.");
        }
        if (formDto.getCountryId() == null) {
            throw new IllegalArgumentException("Debe seleccionar un país.");
        }
        Country country = countryRepository.findById(formDto.getCountryId())
                .orElseThrow(() -> new EntityNotFoundException("No se encontró el país seleccionado."));

        List<Integer> subjectIds = formDto.getSubjectIds() == null
                ? List.of()
                : formDto.getSubjectIds().stream()
                        .filter(id -> id != null)
                        .distinct()
                        .collect(Collectors.toList());
        List<Subject> subjects = subjectRepository.findAllById(subjectIds);
        if (subjects.size() != subjectIds.size()) {
            Set<Integer> foundIds = subjects.stream().map(Subject::getId).collect(Collectors.toSet());
            Set<Integer> missingIds = new LinkedHashSet<>(subjectIds);
            missingIds.removeAll(foundIds);
            throw new EntityNotFoundException("No se encontraron las materias: " + missingIds);
        }

        Student student = studentMapper.toEntity(formDto);
        student.setCountry(country);
        student.setSubjects(new LinkedHashSet<>(subjects));

        if (formDto.getAsignaturas() != null) {
            formDto.getAsignaturas().stream()
                    .filter(this::hasAsignaturaName)
                    .map(asignaturaMapper::toEntity)
                    .forEach(student::addAsignatura);
        }

        Student savedStudent = studentRepository.save(student);
        return studentMapper.toResponseDto(savedStudent);
    }

    @Override
    @Transactional(readOnly = true)
    public StudentResponseDto findStudentById(Integer id) {
        Student student = studentRepository.findWithDetailsById(id)
                .orElseThrow(() -> new EntityNotFoundException("No se encontró el estudiante solicitado."));
        return studentMapper.toResponseDto(student);
    }

    private boolean hasAsignaturaName(AsignaturaFormDto formDto) {
        return formDto != null && formDto.getAsignatura() != null
                && !formDto.getAsignatura().isBlank();
    }
}
