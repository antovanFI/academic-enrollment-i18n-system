package com.tarea03.dao;

import com.tarea03.modelo.Asignatura;
import com.tarea03.modelo.Catalog;
import com.tarea03.modelo.Student;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.PreparedStatementCreator;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Repository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

@Repository
public class StudentDAO {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    public List<Catalog> getCountries() {
        return jdbcTemplate.query("SELECT id, name FROM country", new RowMapper<Catalog>() {
            @Override
            public Catalog mapRow(ResultSet rs, int rowNum) throws SQLException {
                return new Catalog(rs.getInt("id"), rs.getString("name"));
            }
        });
    }

    public List<Catalog> getSubjects() {
        return jdbcTemplate.query("SELECT id, name FROM subject", new RowMapper<Catalog>() {
            @Override
            public Catalog mapRow(ResultSet rs, int rowNum) throws SQLException {
                return new Catalog(rs.getInt("id"), rs.getString("name"));
            }
        });
    }

    public List<Asignatura> getDefaultAsignaturas() {
        return jdbcTemplate.query("SELECT asignatura, semestre, profesor, creditos, salon FROM catalogo_asignatura", new RowMapper<Asignatura>() {
            @Override
            public Asignatura mapRow(ResultSet rs, int rowNum) throws SQLException {
                Asignatura a = new Asignatura();
                a.setAsignatura(rs.getString("asignatura"));
                a.setSemestre(rs.getInt("semestre"));
                a.setProfesor(rs.getString("profesor"));
                a.setCreditos(rs.getInt("creditos"));
                a.setSalon(rs.getString("salon"));
                return a;
            }
        });
    }

    public void saveStudent(final Student s) {
        final String sql = "INSERT INTO student (first_name, last_name, sex, dob, email, section, country_id, first_attempt) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
        KeyHolder keyHolder = new GeneratedKeyHolder();

        jdbcTemplate.update(new PreparedStatementCreator() {
            @Override
            public PreparedStatement createPreparedStatement(Connection connection) throws SQLException {
                PreparedStatement ps = connection.prepareStatement(sql, java.sql.Statement.RETURN_GENERATED_KEYS);
                ps.setString(1, s.getFirstName());
                ps.setString(2, s.getLastName());
                ps.setString(3, s.getSex());
                ps.setString(4, s.getDob());
                ps.setString(5, s.getEmail());
                ps.setString(6, s.getSection());

                if (s.getCountryId() != null) {
                    ps.setInt(7, s.getCountryId());
                } else {
                    ps.setNull(7, java.sql.Types.INTEGER);
                }

                ps.setBoolean(8, s.getFirstAttempt() != null && s.getFirstAttempt());
                return ps;
            }
        }, keyHolder);

        if (keyHolder.getKey() != null) {
            int studentId = keyHolder.getKey().intValue();

            if (s.getSubjectIds() != null) {
                for (Integer subId : s.getSubjectIds()) {
                    jdbcTemplate.update("INSERT INTO student_subject (student_id, subject_id) VALUES (?, ?)", studentId, subId);
                }
            }

            if (s.getAsignaturas() != null) {
                for (Asignatura a : s.getAsignaturas()) {
                    // Seguro contra objetos nulos enviados por saltos de fila en la vista
                    if (a == null || a.getAsignatura() == null) {
                        continue;
                    }

                    jdbcTemplate.update("INSERT INTO asignatura (student_id, asignatura, semestre, profesor, creditos, salon) VALUES (?, ?, ?, ?, ?, ?)",
                            studentId, a.getAsignatura(), a.getSemestre(), a.getProfesor(), a.getCreditos(), a.getSalon());
                }
            }
        }
    }
}