package mx.unam.iimas.pcic.tarea04.dtos;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

/**
 * StudentEnrollmentFormDto
 * DTO mutable con validaciones para enlazar el formulario de inscripción.
 * @version 1.0 27/11/2026
 * @author  Brito Segura Angel
 */
public class StudentEnrollmentFormDto {

    @NotBlank(message = "{form.required}")
    private String firstName;

    @NotBlank(message = "{form.required}")
    private String lastName;

    @NotBlank(message = "{form.required}")
    private String sex;

    private LocalDate dob;

    @NotBlank(message = "{form.required}")
    @Email(message = "{form.email.invalid}")
    private String email;

    @NotBlank(message = "{form.required}")
    private String section;

    @NotNull(message = "{form.country.required}")
    private Integer countryId;

    private Boolean firstAttempt;
    private List<Integer> subjectIds = new ArrayList<>();

    @Valid
    private List<AsignaturaFormDto> asignaturas = new ArrayList<>();

    public String getFirstName() { return firstName; }
    public void setFirstName(String firstName) { this.firstName = firstName; }
    public String getLastName() { return lastName; }
    public void setLastName(String lastName) { this.lastName = lastName; }
    public String getSex() { return sex; }
    public void setSex(String sex) { this.sex = sex; }
    public LocalDate getDob() { return dob; }
    public void setDob(LocalDate dob) { this.dob = dob; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getSection() { return section; }
    public void setSection(String section) { this.section = section; }
    public Integer getCountryId() { return countryId; }
    public void setCountryId(Integer countryId) { this.countryId = countryId; }
    public Boolean getFirstAttempt() { return firstAttempt; }
    public void setFirstAttempt(Boolean firstAttempt) { this.firstAttempt = firstAttempt; }
    public List<Integer> getSubjectIds() { return subjectIds; }
    public void setSubjectIds(List<Integer> subjectIds) { this.subjectIds = subjectIds; }
    public List<AsignaturaFormDto> getAsignaturas() { return asignaturas; }
    public void setAsignaturas(List<AsignaturaFormDto> asignaturas) { this.asignaturas = asignaturas; }
}
