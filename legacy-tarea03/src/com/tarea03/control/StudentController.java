package com.tarea03.control;

import com.tarea03.dao.StudentDAO;
import com.tarea03.modelo.Student;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.servlet.ModelAndView;

@Controller
public class StudentController {

    @Autowired
    private StudentDAO studentDAO;

    @RequestMapping(value = "/index.html", method = RequestMethod.GET)
    public ModelAndView showForm() {
        ModelAndView mav = new ModelAndView("enrollment");

        Student student = new Student();
        // Leemos las asignaturas desde la BD y las precargamos en el modelo
        student.setAsignaturas(studentDAO.getDefaultAsignaturas());

        mav.addObject("student", student);
        mav.addObject("countries", studentDAO.getCountries());
        mav.addObject("subjects", studentDAO.getSubjects());
        return mav;
    }

    @RequestMapping(value = "/register.html", method = RequestMethod.POST)
    public ModelAndView register(@ModelAttribute("student") Student student, BindingResult result) {
        if (result.hasErrors()) {
            System.out.println("ERROR DE BINDING (Datos numéricos vacíos o inválidos): " + result.getAllErrors());
            ModelAndView mav = new ModelAndView("enrollment");
            mav.addObject("countries", studentDAO.getCountries());
            mav.addObject("subjects", studentDAO.getSubjects());
            return mav;
        }

        try {
            studentDAO.saveStudent(student);
            System.out.println("DATOS GUARDADOS EN LA BD CORRECTAMENTE");
        } catch (Exception e) {
            System.out.println("ERROR SQL: " + e.getMessage());
            e.printStackTrace();
        }

        return new ModelAndView("redirect:/index.html");
    }
}