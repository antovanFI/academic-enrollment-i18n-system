package mx.unam.iimas.pcic.tarea04.services.impl;

import jakarta.persistence.EntityNotFoundException;
import mx.unam.iimas.pcic.tarea04.dtos.AsignaturaFileDownloadDto;
import mx.unam.iimas.pcic.tarea04.models.Asignatura;
import mx.unam.iimas.pcic.tarea04.repositories.AsignaturaRepository;
import mx.unam.iimas.pcic.tarea04.services.AsignaturaFileService;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

/**
 * AsignaturaFileServiceImpl
 * Almacena y recupera archivos adjuntos a filas de asignaturas.
 * @version 1.0 27/11/2026
 * @author  Brito Segura Angel
 */
@Service
public class AsignaturaFileServiceImpl implements AsignaturaFileService {

    private static final String DEFAULT_CONTENT_TYPE = "application/octet-stream";

    private final AsignaturaRepository asignaturaRepository;

    public AsignaturaFileServiceImpl(AsignaturaRepository asignaturaRepository) {
        this.asignaturaRepository = asignaturaRepository;
    }

    @Override
    @Transactional(readOnly = true)
    public AsignaturaFileDownloadDto getFileForDownload(Integer asignaturaId) {
        Asignatura asignatura = asignaturaRepository.findById(asignaturaId)
                .orElseThrow(() -> new EntityNotFoundException("No se encontró la asignatura solicitada."));
        byte[] content = asignatura.getArchivoContenido();
        if (content == null || content.length == 0) {
            throw new EntityNotFoundException("La asignatura no tiene un archivo adjunto.");
        }
        String fileName = asignatura.getArchivoNombre() == null
                ? "archivo-asignatura" : asignatura.getArchivoNombre();
        String contentType = asignatura.getArchivoTipo() == null
                ? DEFAULT_CONTENT_TYPE : asignatura.getArchivoTipo();
        return new AsignaturaFileDownloadDto(fileName, contentType, content);
    }

    @Override
    @Transactional
    public void uploadFileToAsignatura(Integer asignaturaId, MultipartFile file) {
        if (file == null || file.isEmpty()) {
            throw new IllegalArgumentException("Debe seleccionar un archivo no vacío.");
        }
        Asignatura asignatura = asignaturaRepository.findById(asignaturaId)
                .orElseThrow(() -> new EntityNotFoundException("No se encontró la asignatura solicitada."));
        try {
            asignatura.setArchivoNombre(file.getOriginalFilename());
            asignatura.setArchivoTipo(file.getContentType() == null
                    ? DEFAULT_CONTENT_TYPE : file.getContentType());
            asignatura.setArchivoContenido(file.getBytes());
            asignaturaRepository.save(asignatura);
        } catch (IOException exception) {
            throw new IllegalArgumentException("No se pudo leer el archivo adjunto.", exception);
        }
    }

    @Override
    @Transactional(readOnly = true)
    public Integer findStudentIdByAsignaturaId(Integer asignaturaId) {
        Asignatura asignatura = asignaturaRepository.findById(asignaturaId)
                .orElseThrow(() -> new EntityNotFoundException("No se encontró la asignatura solicitada."));
        if (asignatura.getStudent() == null) {
            throw new EntityNotFoundException("La asignatura no está asociada a un estudiante.");
        }
        return asignatura.getStudent().getId();
    }
}
