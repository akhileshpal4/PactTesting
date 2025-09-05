package com.epam.enroll.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.Instant;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Enrollment {
    private String id;
    private String studentId;
    private String courseCode;
    private Instant createdAt;
}

