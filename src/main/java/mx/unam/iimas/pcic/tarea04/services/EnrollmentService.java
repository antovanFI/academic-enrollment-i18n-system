package mx.unam.iimas.pcic.tarea04.services;

import mx.unam.iimas.pcic.tarea04.dtos.StudentEnrollmentFormDto;
import mx.unam.iimas.pcic.tarea04.dtos.StudentResponseDto;

/**
 * EnrollmentService
 * Define el registro de estudiantes y la consulta de su confirmación.
 * @version 1.0 27/11/2026
 * @author  Brito Segura Angel
 */
public interface EnrollmentService {

    StudentResponseDto registerStudent(StudentEnrollmentFormDto formDto);

    StudentResponseDto findStudentById(Integer id);
}
