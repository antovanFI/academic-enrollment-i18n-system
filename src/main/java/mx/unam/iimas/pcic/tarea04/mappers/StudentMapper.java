package mx.unam.iimas.pcic.tarea04.mappers;

import mx.unam.iimas.pcic.tarea04.dtos.StudentEnrollmentFormDto;
import mx.unam.iimas.pcic.tarea04.dtos.StudentResponseDto;
import mx.unam.iimas.pcic.tarea04.models.Country;
import mx.unam.iimas.pcic.tarea04.models.Student;
import mx.unam.iimas.pcic.tarea04.models.Subject;
import org.springframework.stereotype.Component;

import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

/**
 * StudentMapper
 * Convierte entidades Student a DTOs de lectura y formularios a entidades.
 * @version 1.0 27/11/2026
 * @author  Brito Segura Angel
 */
@Component
public class StudentMapper {

    private final AsignaturaMapper asignaturaMapper;

    public StudentMapper(AsignaturaMapper asignaturaMapper) {
        this.asignaturaMapper = asignaturaMapper;
    }

    public StudentResponseDto toResponseDto(Student entity) {
        if (entity == null) {
            return null;
        }
        List<String> subjects = entity.getSubjects() == null
                ? Collections.emptyList()
                : entity.getSubjects().stream()
                        .map(Subject::getName)
                        .collect(Collectors.toList());
        List<mx.unam.iimas.pcic.tarea04.dtos.AsignaturaResponseDto> asignaturas =
                entity.getAsignaturas() == null
                        ? Collections.emptyList()
                        : entity.getAsignaturas().stream()
                                .map(asignaturaMapper::toResponseDto)
                                .collect(Collectors.toList());
        return new StudentResponseDto(
                entity.getId(), entity.getFirstName(), entity.getLastName(),
                entity.getSex(), entity.getDob(), entity.getEmail(), entity.getSection(),
                entity.getCountry() == null ? null : entity.getCountry().getName(),
                entity.getFirstAttempt(), subjects, asignaturas
        );
    }

    public Student toEntity(StudentEnrollmentFormDto dto) {
        if (dto == null) {
            return null;
        }
        Student entity = new Student();
        entity.setFirstName(dto.getFirstName());
        entity.setLastName(dto.getLastName());
        entity.setSex(dto.getSex());
        entity.setDob(dto.getDob());
        entity.setEmail(dto.getEmail());
        entity.setSection(dto.getSection());
        entity.setFirstAttempt(dto.getFirstAttempt());

        if (dto.getCountryId() != null) {
            Country country = new Country();
            country.setId(dto.getCountryId());
            entity.setCountry(country);
        }
        if (dto.getSubjectIds() != null) {
            entity.setSubjects(dto.getSubjectIds().stream()
                    .filter(id -> id != null)
                    .map(id -> {
                        Subject subject = new Subject();
                        subject.setId(id);
                        return subject;
                    })
                    .collect(Collectors.toCollection(java.util.LinkedHashSet::new)));
        }
        if (dto.getAsignaturas() != null) {
            dto.getAsignaturas().stream()
                    .filter(form -> form != null && form.getAsignatura() != null
                            && !form.getAsignatura().isBlank())
                    .map(asignaturaMapper::toEntity)
                    .forEach(entity::addAsignatura);
        }
        return entity;
    }
}
