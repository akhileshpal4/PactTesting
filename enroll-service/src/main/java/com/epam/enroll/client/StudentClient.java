package com.epam.enroll.client;

import com.epam.enroll.model.Student;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestTemplate;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

@Component
public class StudentClient {
    private final RestTemplate restTemplate;
    private String baseUrl;

    public StudentClient(RestTemplate restTemplate, @Value("${student.service.base-url:http://localhost:8081}") String baseUrl) {
        this.restTemplate = restTemplate;
        this.baseUrl = baseUrl;
    }

    public void setBaseUrl(String baseUrl) { // for tests
        this.baseUrl = baseUrl;
    }

    public Optional<Student> getStudent(String id) {
        try {
            Student student = restTemplate.getForObject(baseUrl + "/students/" + id, Student.class);
            return Optional.ofNullable(student);
        } catch (HttpClientErrorException.NotFound e) {
            return Optional.empty();
        }
    }

    public Student createStudent(Student student) {
        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_JSON);
        Map<String, Object> body = new HashMap<>();
        body.put("name", student.getName());
        body.put("email", student.getEmail());
        HttpEntity<Map<String, Object>> entity = new HttpEntity<>(body, headers);
        return restTemplate.postForObject(baseUrl + "/students", entity, Student.class);
    }
}
