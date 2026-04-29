package com.example.studentapp.repository;

import com.example.studentapp.model.Student;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Repository;

import java.sql.PreparedStatement;
import java.sql.Statement;
import java.util.List;
import java.util.Optional;

/**
 * JDBC implementation of StudentRepository using JdbcTemplate.
 * No ORM (Hibernate) is used — all SQL is written manually.
 */
@Repository
public class StudentRepositoryImpl implements StudentRepository {

    private final JdbcTemplate jdbcTemplate;

    // ── Row Mapper ────────────────────────────────────────────────────────────

    /**
     * Maps a ResultSet row to a Student object.
     */
    private final RowMapper<Student> studentRowMapper = (rs, rowNum) -> new Student(
            rs.getInt("id"),
            rs.getString("name"),
            rs.getString("email"),
            rs.getString("course")
    );

    // ── Constructor Injection ─────────────────────────────────────────────────

    public StudentRepositoryImpl(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    // ── CREATE ────────────────────────────────────────────────────────────────

    /**
     * Inserts a new student record and returns the saved student (with generated ID).
     */
    @Override
    public Student save(Student student) {
        String sql = "INSERT INTO students (name, email, course) VALUES (?, ?, ?)";

        KeyHolder keyHolder = new GeneratedKeyHolder();

        jdbcTemplate.update(connection -> {
            PreparedStatement ps = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
            ps.setString(1, student.getName());
            ps.setString(2, student.getEmail());
            ps.setString(3, student.getCourse());
            return ps;
        }, keyHolder);

        Integer generatedId = keyHolder.getKey().intValue();
        student.setId(generatedId);
        return student;
    }

    // ── READ ──────────────────────────────────────────────────────────────────

    /**
     * Retrieves all student records from the database.
     */
    @Override
    public List<Student> findAll() {
        String sql = "SELECT id, name, email, course FROM students";
        return jdbcTemplate.query(sql, studentRowMapper);
    }

    /**
     * Retrieves a single student by primary key.
     */
    @Override
    public Optional<Student> findById(Integer id) {
        String sql = "SELECT id, name, email, course FROM students WHERE id = ?";
        List<Student> results = jdbcTemplate.query(sql, studentRowMapper, id);
        return results.isEmpty() ? Optional.empty() : Optional.of(results.get(0));
    }

    // ── UPDATE ────────────────────────────────────────────────────────────────

    /**
     * Updates name, email, and course of an existing student by ID.
     */
    @Override
    public Student update(Integer id, Student student) {
        String sql = "UPDATE students SET name = ?, email = ?, course = ? WHERE id = ?";
        jdbcTemplate.update(sql, student.getName(), student.getEmail(), student.getCourse(), id);
        student.setId(id);
        return student;
    }

    // ── DELETE ────────────────────────────────────────────────────────────────

    /**
     * Deletes a student record by primary key.
     */
    @Override
    public void deleteById(Integer id) {
        String sql = "DELETE FROM students WHERE id = ?";
        jdbcTemplate.update(sql, id);
    }
}
