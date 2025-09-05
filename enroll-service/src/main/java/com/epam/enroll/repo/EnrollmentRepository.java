package com.epam.enroll.repo;

import com.epam.enroll.model.Enrollment;
import org.springframework.stereotype.Repository;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;

@Repository
public class EnrollmentRepository {
    private final Map<String, Enrollment> storage = new ConcurrentHashMap<>();

    public Enrollment save(Enrollment enrollment) {
        if (enrollment.getId() == null || enrollment.getId().isBlank()) {
            enrollment.setId(UUID.randomUUID().toString());
        }
        storage.put(enrollment.getId(), enrollment);
        return enrollment;
    }

    public List<Enrollment> findAll() {
        return new ArrayList<>(storage.values());
    }
}

