package com.epam.student.service;

import com.epam.student.model.Student;
import com.epam.student.repo.StudentRepository;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class StudentService {
    private final StudentRepository repository;

    public StudentService(StudentRepository repository) {
        this.repository = repository;
    }

    public Optional<Student> findById(String id) {
        return repository.findById(id);
    }

    public Student create(Student student) {
        return repository.save(student);
    }
}

