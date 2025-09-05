package com.epam.enroll.web;

import com.epam.enroll.model.Enrollment;
import com.epam.enroll.service.EnrollmentService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.Optional;

@RestController
@RequestMapping("/enrollments")
public class EnrollmentController {

    private final EnrollmentService service;

    public EnrollmentController(EnrollmentService service) {
        this.service = service;
    }

    public record NewEnrollmentRequest(String name, String email, String courseCode) {}
    public record ExistingEnrollmentRequest(String studentId, String courseCode) {}

    @PostMapping("/new")
    public ResponseEntity<Enrollment> enrollNew(@RequestBody NewEnrollmentRequest req) {
        Enrollment enrollment = service.enrollNew(req.name(), req.email(), req.courseCode());
        return ResponseEntity.created(URI.create("/enrollments/" + enrollment.getId())).body(enrollment);
    }

    @PostMapping("/existing")
    public ResponseEntity<Enrollment> enrollExisting(@RequestBody ExistingEnrollmentRequest req) {
        Optional<Enrollment> enrollment = service.enrollExisting(req.studentId(), req.courseCode());
        return enrollment.map(e -> ResponseEntity.created(URI.create("/enrollments/" + e.getId())).body(e))
                .orElse(ResponseEntity.notFound().build());
    }
}

