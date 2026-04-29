package com.example.studentapp.service;

import com.example.studentapp.model.Student;
import com.example.studentapp.repository.StudentRepository;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * Service layer: contains business logic and delegates persistence
 * to the repository layer.
 */
@Service
public class StudentService {

    private final StudentRepository studentRepository;

    // ── Constructor Injection ─────────────────────────────────────────────────

    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    // ── Business Methods ──────────────────────────────────────────────────────

    /**
     * Creates a new student after basic validation.
     */
    public Student createStudent(Student student) {
        validateStudent(student);
        return studentRepository.save(student);
    }

    /**
     * Returns all students in the database.
     */
    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }

    /**
     * Returns a student by ID, or throws if not found.
     */
    public Student getStudentById(Integer id) {
        return studentRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Student not found with id: " + id));
    }

    /**
     * Updates an existing student. Throws if ID does not exist.
     */
    public Student updateStudent(Integer id, Student student) {
        // Verify the student exists before updating
        getStudentById(id);
        validateStudent(student);
        return studentRepository.update(id, student);
    }

    /**
     * Deletes a student by ID. Throws if ID does not exist.
     */
    public void deleteStudent(Integer id) {
        // Verify the student exists before deleting
        getStudentById(id);
        studentRepository.deleteById(id);
    }

    // ── Private Helpers ───────────────────────────────────────────────────────

    private void validateStudent(Student student) {
        if (student.getName() == null || student.getName().isBlank()) {
            throw new IllegalArgumentException("Student name must not be empty.");
        }
        if (student.getEmail() == null || student.getEmail().isBlank()) {
            throw new IllegalArgumentException("Student email must not be empty.");
        }
        if (student.getCourse() == null || student.getCourse().isBlank()) {
            throw new IllegalArgumentException("Student course must not be empty.");
        }
    }
}
