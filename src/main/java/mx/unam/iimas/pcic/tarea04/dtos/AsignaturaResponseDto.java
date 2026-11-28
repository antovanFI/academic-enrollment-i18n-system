package mx.unam.iimas.pcic.tarea04.dtos;

/**
 * AsignaturaResponseDto
 * Datos de lectura de una asignatura y el estado de su archivo adjunto.
 * @version 1.0 27/11/2026
 * @author  Brito Segura Angel
 */
public record AsignaturaResponseDto(
        Integer id,
        String asignatura,
        Integer semestre,
        String profesor,
        Integer creditos,
        String salon,
        String archivoNombre,
        String archivoTipo,
        boolean tieneArchivo
) {
}
