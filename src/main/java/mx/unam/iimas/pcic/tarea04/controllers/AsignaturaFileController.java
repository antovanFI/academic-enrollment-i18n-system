package mx.unam.iimas.pcic.tarea04.controllers;

import mx.unam.iimas.pcic.tarea04.dtos.AsignaturaFileDownloadDto;
import mx.unam.iimas.pcic.tarea04.services.AsignaturaFileService;
import org.springframework.http.ContentDisposition;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;

import java.nio.charset.StandardCharsets;

/**
 * AsignaturaFileController
 * Atiende la descarga y actualización de archivos adjuntos de asignaturas.
 * @version 1.0 27/11/2026
 * @author  Brito Segura Angel
 */
@Controller
public class AsignaturaFileController {

    private static final MediaType DEFAULT_CONTENT_TYPE = MediaType.APPLICATION_OCTET_STREAM;

    private final AsignaturaFileService asignaturaFileService;

    public AsignaturaFileController(AsignaturaFileService asignaturaFileService) {
        this.asignaturaFileService = asignaturaFileService;
    }

    @GetMapping("/asignaturas/{id}/download")
    public ResponseEntity<byte[]> downloadFile(@PathVariable Integer id) {
        AsignaturaFileDownloadDto file = asignaturaFileService.getFileForDownload(id);
        MediaType contentType;
        try {
            contentType = file.contentType() == null
                    ? DEFAULT_CONTENT_TYPE : MediaType.parseMediaType(file.contentType());
        } catch (IllegalArgumentException exception) {
            contentType = DEFAULT_CONTENT_TYPE;
        }
        ContentDisposition disposition = ContentDisposition.attachment()
                .filename(file.fileName(), StandardCharsets.UTF_8)
                .build();
        return ResponseEntity.ok()
                .contentType(contentType)
                .header(HttpHeaders.CONTENT_DISPOSITION, disposition.toString())
                .body(file.content());
    }

    @PostMapping("/asignaturas/{id}/upload")
    public String uploadFile(@PathVariable Integer id, @RequestParam("file") MultipartFile file) {
        asignaturaFileService.uploadFileToAsignatura(id, file);
        Integer studentId = asignaturaFileService.findStudentIdByAsignaturaId(id);
        return "redirect:/confirmation/" + studentId;
    }
}
