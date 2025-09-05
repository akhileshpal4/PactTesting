package com.epam.enroll.contract;

import au.com.dius.pact.consumer.MockServer;
import au.com.dius.pact.consumer.dsl.PactDslJsonBody;
import au.com.dius.pact.consumer.dsl.PactDslWithProvider; // V3 DSL builder
import au.com.dius.pact.consumer.junit5.PactConsumerTestExt;
import au.com.dius.pact.consumer.junit5.PactTestFor;
import au.com.dius.pact.core.model.annotations.Pact; // Correct JUnit5 Pact annotation
import au.com.dius.pact.core.model.RequestResponsePact; // V3 pact type
import au.com.dius.pact.core.model.PactSpecVersion;
import com.epam.enroll.client.StudentClient;
import com.epam.enroll.model.Student;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.web.client.RestTemplate;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

@PactTestFor(providerName = "student-service", pactVersion = PactSpecVersion.V3)
@ExtendWith(PactConsumerTestExt.class)
public class StudentClientPactTest {

    @Pact(consumer = "enroll-service", provider = "student-service")
    public RequestResponsePact getStudentPact(PactDslWithProvider builder) {
        return builder
                .given("student with id 123 exists")
                .uponReceiving("a request to GET an existing student")
                .path("/students/123")
                .method("GET")
                .willRespondWith()
                .status(200)
                .headers(java.util.Map.of("Content-Type", "application/json"))
                .body(new PactDslJsonBody()
                        .stringValue("id", "123")
                        .stringValue("name", "John Doe")
                        .stringMatcher("email", "[^@]+@[^@]+", "john.doe@example.com"))
                .toPact();
    }

    @Pact(consumer = "enroll-service", provider = "student-service")
    public RequestResponsePact createStudentPact(PactDslWithProvider builder) {
        return builder
                .given("student does not exist yet")
                .uponReceiving("a request to create a new student")
                .path("/students")
                .method("POST")
                .headers("Content-Type", "application/json")
                .body(new PactDslJsonBody()
                        .stringValue("name", "Alice")
                        .stringMatcher("email", "[^@]+@[^@]+", "alice@example.com"))
                .willRespondWith()
                .status(201)
                .headers(java.util.Map.of("Content-Type", "application/json"))
                .body(new PactDslJsonBody()
                        .stringType("id")
                        .stringValue("name", "Alice")
                        .stringMatcher("email", "[^@]+@[^@]+", "alice@example.com"))
                .toPact();
    }

    @Test
    @PactTestFor(pactMethod = "getStudentPact")
    void verifyGetStudent(MockServer mockServer) {
        StudentClient client = new StudentClient(new RestTemplate(), mockServer.getUrl());
        Optional<Student> student = client.getStudent("123");
        assertTrue(student.isPresent());
        assertEquals("123", student.get().getId());
        assertEquals("John Doe", student.get().getName());
    }

    @Test
    @PactTestFor(pactMethod = "createStudentPact")
    void verifyCreateStudent(MockServer mockServer) {
        StudentClient client = new StudentClient(new RestTemplate(), mockServer.getUrl());
        Student created = client.createStudent(new Student(null, "Alice", "alice@example.com"));
        assertNotNull(created.getId());
        assertEquals("Alice", created.getName());
        assertEquals("alice@example.com", created.getEmail());
    }
}
