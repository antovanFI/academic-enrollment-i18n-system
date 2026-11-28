package mx.unam.iimas.pcic.tarea04.controllers;

import jakarta.validation.Valid;
import mx.unam.iimas.pcic.tarea04.dtos.StudentEnrollmentFormDto;
import mx.unam.iimas.pcic.tarea04.dtos.StudentResponseDto;
import mx.unam.iimas.pcic.tarea04.services.CatalogService;
import mx.unam.iimas.pcic.tarea04.services.EnrollmentService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

/**
 * EnrollmentController
 * Atiende el formulario de inscripción y la vista de confirmación del registro.
 * @version 1.0 27/11/2026
 * @author  Brito Segura Angel
 */
@Controller
public class EnrollmentController {

    private final CatalogService catalogService;
    private final EnrollmentService enrollmentService;

    public EnrollmentController(CatalogService catalogService, EnrollmentService enrollmentService) {
        this.catalogService = catalogService;
        this.enrollmentService = enrollmentService;
    }

    @GetMapping({"/", "/enrollment"})
    public String showEnrollmentForm(Model model) {
        StudentEnrollmentFormDto form = new StudentEnrollmentFormDto();
        form.setAsignaturas(catalogService.getDefaultAsignaturasForForm());
        model.addAttribute("studentForm", form);
        addCatalogs(model);
        return "enrollment";
    }

    @PostMapping("/register")
    public String registerStudent(
            @Valid @ModelAttribute("studentForm") StudentEnrollmentFormDto formDto,
            BindingResult bindingResult,
            Model model) {
        if (bindingResult.hasErrors()) {
            addCatalogs(model);
            return "enrollment";
        }
        StudentResponseDto registeredStudent = enrollmentService.registerStudent(formDto);
        return "redirect:/confirmation/" + registeredStudent.id();
    }

    @GetMapping("/confirmation/{id}")
    public String showConfirmation(@PathVariable Integer id, Model model) {
        model.addAttribute("student", enrollmentService.findStudentById(id));
        return "confirmation";
    }

    private void addCatalogs(Model model) {
        model.addAttribute("countries", catalogService.findAllCountries());
        model.addAttribute("subjects", catalogService.findAllSubjects());
    }
}
