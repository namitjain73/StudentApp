package com.example.studentapp.repository;

import com.example.studentapp.model.Student;

import java.util.List;
import java.util.Optional;

/**
 * Repository interface declaring all CRUD operations for Student.
 */
public interface StudentRepository {

    Student          save(Student student);
    List<Student>    findAll();
    Optional<Student> findById(Integer id);
    Student          update(Integer id, Student student);
    void             deleteById(Integer id);
}
