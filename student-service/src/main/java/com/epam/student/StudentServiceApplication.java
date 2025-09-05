package com.epam.student;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import com.epam.student.repo.StudentRepository;
import com.epam.student.model.Student;

@SpringBootApplication
public class StudentServiceApplication {
    public static void main(String[] args) {
        SpringApplication.run(StudentServiceApplication.class, args);
    }

    @Bean
    CommandLineRunner seedData(StudentRepository repo) {
        return args -> {
            // Seed a known student for manual testing /students/123
            if (repo.findById("123").isEmpty()) {
                repo.save(new Student("123", "John Doe", "john.doe@example.com"));
            }
        };
    }
}
