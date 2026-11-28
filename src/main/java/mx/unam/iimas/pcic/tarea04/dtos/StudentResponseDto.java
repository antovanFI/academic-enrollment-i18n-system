package mx.unam.iimas.pcic.tarea04.dtos;

import java.time.LocalDate;
import java.util.List;

/**
 * StudentResponseDto
 * Datos inmutables de inscripción para lectura y confirmación.
 * @version 1.0 27/11/2026
 * @author  Brito Segura Angel
 */
public record StudentResponseDto(
        Integer id,
        String firstName,
        String lastName,
        String sex,
        LocalDate dob,
        String email,
        String section,
        String countryName,
        Boolean firstAttempt,
        List<String> subjects,
        List<AsignaturaResponseDto> asignaturas
) {
}
