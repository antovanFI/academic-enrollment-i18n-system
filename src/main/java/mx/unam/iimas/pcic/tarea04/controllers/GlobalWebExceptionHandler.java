package mx.unam.iimas.pcic.tarea04.controllers;

import jakarta.persistence.EntityNotFoundException;
import org.springframework.context.MessageSource;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.multipart.MaxUploadSizeExceededException;

import jakarta.servlet.http.HttpServletRequest;

import java.util.Locale;

/**
 * GlobalWebExceptionHandler
 * Presenta errores de negocio y carga como mensajes localizados para el usuario.
 * @version 1.0 27/11/2026
 * @author  Brito Segura Angel
 */
@ControllerAdvice(annotations = Controller.class)
public class GlobalWebExceptionHandler {

    private final MessageSource messageSource;

    public GlobalWebExceptionHandler(MessageSource messageSource) {
        this.messageSource = messageSource;
    }

    @ModelAttribute("currentPath")
    public String currentPath(HttpServletRequest request) {
        return request.getRequestURI();
    }

    @ExceptionHandler(MaxUploadSizeExceededException.class)
    public String handleMaxUploadSize(MaxUploadSizeExceededException exception, Model model, Locale locale) {
        return renderError("error.upload.tooLarge", model, locale);
    }

    @ExceptionHandler(EntityNotFoundException.class)
    public String handleNotFound(EntityNotFoundException exception, Model model, Locale locale) {
        return renderError("error.record.notFound", model, locale);
    }

    @ExceptionHandler(IllegalArgumentException.class)
    public String handleInvalidRequest(IllegalArgumentException exception, Model model, Locale locale) {
        return renderError("error.request.invalid", model, locale);
    }

    private String renderError(String messageKey, Model model, Locale locale) {
        model.addAttribute("errorMessage", messageSource.getMessage(messageKey, null, locale));
        return "error";
    }
}
