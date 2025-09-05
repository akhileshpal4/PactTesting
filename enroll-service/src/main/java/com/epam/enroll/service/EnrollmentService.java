package com.epam.enroll.service;

import com.epam.enroll.client.StudentClient;
import com.epam.enroll.model.Enrollment;
import com.epam.enroll.model.Student;
import com.epam.enroll.repo.EnrollmentRepository;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.Optional;

@Service
public class EnrollmentService {
    private final EnrollmentRepository repository;
    private final StudentClient studentClient;

    public EnrollmentService(EnrollmentRepository repository, StudentClient studentClient) {
        this.repository = repository;
        this.studentClient = studentClient;
    }

    public Optional<Enrollment> enrollExisting(String studentId, String courseCode) {
        return studentClient.getStudent(studentId)
                .map(s -> repository.save(new Enrollment(null, s.getId(), courseCode, Instant.now())));
    }

    public Enrollment enrollNew(String name, String email, String courseCode) {
        Student created = studentClient.createStudent(new Student(null, name, email));
        return repository.save(new Enrollment(null, created.getId(), courseCode, Instant.now()));
    }
}

