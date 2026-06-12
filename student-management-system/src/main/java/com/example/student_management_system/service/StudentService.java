package com.example.student_management_system.service;

// Student Entity import ki hai
import com.example.student_management_system.entity.Student;

// Repository import ki hai jisse database se baat hogi
import com.example.student_management_system.repository.StudentRepository;

// Spring ko batata hai ki ye Service class hai
import org.springframework.stereotype.Service;

// List return karne ke liye
import java.util.List;

// Spring Boot ko batata hai ki ye Service Layer hai
@Service
public class StudentService {

    // Repository ka object reference
    private final StudentRepository studentRepository;

    // Constructor Injection
    // Spring khud StudentRepository ka object bhej dega
    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    // Student ko database me save karne wala method
    public Student saveStudent(Student student) {

        // Repository ke save() method se data DB me save hoga
        return studentRepository.save(student);
    }

    // Database se saare students laane wala method
    public List<Student> getAllStudents() {

        // findAll() sabhi records return karta hai
        return studentRepository.findAll();
    }
}