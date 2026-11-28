package mx.unam.iimas.pcic.tarea04.services;

import mx.unam.iimas.pcic.tarea04.dtos.AsignaturaFileDownloadDto;
import org.springframework.web.multipart.MultipartFile;

/**
 * AsignaturaFileService
 * Define operaciones para consultar y actualizar archivos de asignaturas.
 * @version 1.0 27/11/2026
 * @author  Brito Segura Angel
 */
public interface AsignaturaFileService {

    AsignaturaFileDownloadDto getFileForDownload(Integer asignaturaId);

    void uploadFileToAsignatura(Integer asignaturaId, MultipartFile file);

    Integer findStudentIdByAsignaturaId(Integer asignaturaId);
}
