package com.epam.student.contract;

import au.com.dius.pact.provider.junit5.*;
import au.com.dius.pact.provider.junitsupport.Consumer;
import au.com.dius.pact.provider.junitsupport.Provider;
import au.com.dius.pact.provider.junitsupport.loader.PactFolder;
import au.com.dius.pact.provider.junitsupport.State;
import au.com.dius.pact.provider.junitsupport.VerificationReports;
import com.epam.student.model.Student;
import com.epam.student.repo.StudentRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.TestTemplate;
import org.junit.jupiter.api.extension.ExtendWith;
import org.junit.jupiter.api.TestInstance;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.server.LocalServerPort;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
@Provider("student-service")
@Consumer("enroll-service")
@PactFolder("../enroll-service/target/pacts")
@VerificationReports({"console"})
@TestInstance(TestInstance.Lifecycle.PER_CLASS)
public class StudentProviderPactVerificationTest {

    @LocalServerPort
    int port;

    @Autowired
    StudentRepository repository;

    @BeforeEach
    void before(PactVerificationContext context) {
        context.setTarget(new HttpTestTarget("localhost", port));
    }

    @TestTemplate
    @ExtendWith(PactVerificationInvocationContextProvider.class)
    void pactVerificationTestTemplate(PactVerificationContext context) {
        context.verifyInteraction();
    }

    @State("student with id 123 exists")
    void studentWithId123Exists() {
        repository.save(new Student("123", "John Doe", "john.doe@example.com"));
    }

    @State("student does not exist yet")
    void studentDoesNotExistYet() {
        // No setup required; absence is default state.
    }
}

