package mx.unam.iimas.pcic.tarea04.mappers;

import mx.unam.iimas.pcic.tarea04.dtos.AsignaturaFormDto;
import mx.unam.iimas.pcic.tarea04.dtos.AsignaturaResponseDto;
import mx.unam.iimas.pcic.tarea04.models.Asignatura;
import mx.unam.iimas.pcic.tarea04.models.CatalogoAsignatura;
import org.springframework.stereotype.Component;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

/**
 * AsignaturaMapper
 * Convierte explícitamente entidades de asignatura y DTOs de formulario o respuesta.
 * @version 1.0 27/11/2026
 * @author  Brito Segura Angel
 */
@Component
public class AsignaturaMapper {

    public AsignaturaResponseDto toResponseDto(Asignatura entity) {
        if (entity == null) {
            return null;
        }
        return new AsignaturaResponseDto(
                entity.getId(), entity.getAsignatura(), entity.getSemestre(),
                entity.getProfesor(), entity.getCreditos(), entity.getSalon(),
                entity.getArchivoNombre(), entity.getArchivoTipo(),
                entity.getArchivoNombre() != null
        );
    }

    public AsignaturaFormDto toFormDto(CatalogoAsignatura catalogo) {
        if (catalogo == null) {
            return null;
        }
        AsignaturaFormDto dto = new AsignaturaFormDto();
        dto.setCatalogoAsignaturaId(catalogo.getId());
        dto.setAsignatura(catalogo.getAsignatura());
        dto.setSemestre(catalogo.getSemestre());
        dto.setProfesor(catalogo.getProfesor());
        dto.setCreditos(catalogo.getCreditos());
        dto.setSalon(catalogo.getSalon());
        return dto;
    }

    public Asignatura toEntity(AsignaturaFormDto dto) {
        if (dto == null) {
            return null;
        }
        Asignatura entity = new Asignatura();
        entity.setAsignatura(dto.getAsignatura());
        entity.setSemestre(dto.getSemestre());
        entity.setProfesor(dto.getProfesor());
        entity.setCreditos(dto.getCreditos());
        entity.setSalon(dto.getSalon());

        MultipartFile archivo = dto.getArchivo();
        if (archivo != null && !archivo.isEmpty()) {
            entity.setArchivoNombre(archivo.getOriginalFilename());
            entity.setArchivoTipo(archivo.getContentType());
            try {
                entity.setArchivoContenido(archivo.getBytes());
            } catch (IOException exception) {
                throw new IllegalArgumentException("No se pudo leer el archivo adjunto.", exception);
            }
        }
        return entity;
    }
}
