package mx.unam.iimas.pcic.tarea04.dtos;

/**
 * AsignaturaFileDownloadDto
 * Contenido y metadatos de un archivo adjunto para su descarga.
 * @version 1.0 27/11/2026
 * @author  Brito Segura Angel
 */
public record AsignaturaFileDownloadDto(String fileName, String contentType, byte[] content) {
}
