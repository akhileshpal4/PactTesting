package com.epam.student.repo;

import com.epam.student.model.Student;
import org.springframework.stereotype.Repository;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

@Repository
public class StudentRepository {
    private final Map<String, Student> storage = new ConcurrentHashMap<>();

    public Optional<Student> findById(String id) {
        return Optional.ofNullable(storage.get(id));
    }

    public Student save(Student student) {
        if (student.getId() == null || student.getId().isBlank()) {
            student.setId(UUID.randomUUID().toString());
        }
        storage.put(student.getId(), student);
        return student;
    }
}

