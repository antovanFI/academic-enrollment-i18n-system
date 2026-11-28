<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib uri="http://www.springframework.org/tags/form" prefix="form" %>
<!DOCTYPE html>
<html>
<head>
    <title>Enrollment Form</title>
    <!-- CSS Dependencies -->
    <link rel="stylesheet" href="https://code.jquery.com/ui/1.13.2/themes/base/jquery-ui.css">
    <link href="https://cdn.jsdelivr.net/npm/select2@4.1.0-rc.0/dist/css/select2.min.css" rel="stylesheet" />
    <link rel="stylesheet" href="https://cdn.datatables.net/1.13.6/css/jquery.dataTables.min.css">
    <style>
        body { background-color: #b2e6f0; font-family: Arial, sans-serif; padding: 20px; }
        .form-container { max-width: 800px; margin: 0 auto; }
        .row { margin-bottom: 15px; display: flex; align-items: center; }
        .row label { width: 150px; font-weight: bold; }
        .row input[type="text"], .row select { width: 300px; padding: 5px; }
        .table-wrapper { margin-top: 20px; background: white; padding: 10px; border-radius: 5px; }
        .btn-register { float: right; padding: 10px 20px; background-color: #4a90e2; color: white; border: none; cursor: pointer; margin-top: 15px; }
        .btn-add { margin-bottom: 10px; padding: 5px 10px; cursor: pointer; }
    </style>
</head>
<body>
<div class="form-container">
    <h2>Enrollment Form</h2>
    <form:form action="register.html" method="POST" modelAttribute="student" id="studentForm">

        <div class="row">
            <label>First Name</label>
            <form:input path="firstName" />
        </div>
        <div class="row">
            <label>Last Name</label>
            <form:input path="lastName" />
        </div>
        <div class="row">
            <label>Sex</label>
            <form:radiobutton path="sex" value="Male" label=" Male " />
            <form:radiobutton path="sex" value="Female" label=" Female" />
        </div>
        <div class="row">
            <label>Date of birth</label>
            <form:input path="dob" id="dob" readonly="true" />
        </div>
        <div class="row">
            <label>Email</label>
            <form:input path="email" />
        </div>
        <div class="row">
            <label>Section</label>
            <form:radiobutton path="section" value="Graduate" label=" Graduate " />
            <form:radiobutton path="section" value="Post Graduate" label=" Post Graduate " />
            <form:radiobutton path="section" value="Research" label=" Research" />
        </div>
        <div class="row">
            <label>Country</label>
            <form:select path="countryId" id="countrySelect">
                <form:option value="" label="Select Country" />
                <form:options items="${countries}" itemValue="id" itemLabel="name" />
            </form:select>
        </div>
        <div class="row">
            <label>First Attempt?</label>
            <form:checkbox path="firstAttempt" />
        </div>
        <div class="row">
            <label>Subjects</label>
            <form:select path="subjectIds" multiple="true" cssStyle="height: 80px;">
                <form:options items="${subjects}" itemValue="id" itemLabel="name" />
            </form:select>
        </div>

        <div class="table-wrapper">
            <table id="asignaturasTable" class="display" style="width:100%">
                <thead>
                    <tr style="background-color: #2c3e50; color: white;">
                        <th>Asignatura</th>
                        <th>Semestre</th>
                        <th>Profesor</th>
                        <th>Creditos</th>
                        <th>Salón</th>
                        <th>Acción</th>
                    </tr>
                </thead>
                <tbody>
                  <c:forEach items="${student.asignaturas}" var="asig" varStatus="status">
                    <tr>
                      <td><input type="text" name="asignaturas[${status.index}].asignatura" value="${asig.asignatura}" style="width: 90%;"></td>
                      <td><input type="number" name="asignaturas[${status.index}].semestre" value="${asig.semestre}" style="width: 90%;"></td>
                      <td><input type="text" name="asignaturas[${status.index}].profesor" value="${asig.profesor}" style="width: 90%;"></td>
                      <td><input type="number" name="asignaturas[${status.index}].creditos" value="${asig.creditos}" style="width: 90%;"></td>
                      <td><input type="text" name="asignaturas[${status.index}].salon" value="${asig.salon}" style="width: 90%;"></td>
                      <td><button type="button" class="removeRow" style="color:red; cursor:pointer;">Eliminar</button></td>
                    </tr>
                  </c:forEach>
                </tbody>
            </table>
        </div>

        <button type="submit" class="btn-register">Register</button>
    </form:form>
</div>

<!-- JS Dependencies -->
<script src="https://code.jquery.com/jquery-3.7.1.min.js"></script>
<script src="https://code.jquery.com/ui/1.13.2/jquery-ui.min.js"></script>
<script src="https://cdn.jsdelivr.net/npm/select2@4.1.0-rc.0/dist/js/select2.min.js"></script>
<script src="https://cdn.datatables.net/1.13.6/js/jquery.dataTables.min.js"></script>

<script>
    $(document).ready(function() {
        // Componente 1: Datepicker
        $('#dob').datepicker({ dateFormat: 'yy-mm-dd' });

        // Componente 2: Select2
        $('#countrySelect').select2({ placeholder: "Select Country" });

        // Componente 3: DataTables
        var table = $('#asignaturasTable').DataTable({
            "paging": false, // Desactivado para garantizar que los inputs se envíen en el Submit clásico
            "searching": false,
            "info": false,
            "ordering": false
        });

        // Lógica para Eliminar fila
        $('#asignaturasTable tbody').on('click', '.removeRow', function () {
            table.row($(this).parents('tr')).remove().draw();
        });

        // REINDEXAR JUSTO ANTES DE HACER EL SUBMIT
        $('#studentForm').on('submit', function() {
            $('#asignaturasTable tbody tr').each(function(index) {
                $(this).find('td:eq(0) input').attr('name', 'asignaturas[' + index + '].asignatura');
                $(this).find('td:eq(1) input').attr('name', 'asignaturas[' + index + '].semestre');
                $(this).find('td:eq(2) input').attr('name', 'asignaturas[' + index + '].profesor');
                $(this).find('td:eq(3) input').attr('name', 'asignaturas[' + index + '].creditos');
                $(this).find('td:eq(4) input').attr('name', 'asignaturas[' + index + '].salon');
            });
        });
    });
</script>
</body>
</html>