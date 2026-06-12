package com.example.student_management_system.controller;

// Student Entity import
import com.example.student_management_system.entity.Student;

// Service import
import com.example.student_management_system.service.StudentService;

// REST API ke annotations
import org.springframework.web.bind.annotation.*;

// List return karne ke liye
import java.util.List;

// Is class ko REST Controller banata hai
@RestController

// Saare endpoints /students se start honge
@RequestMapping("/students")
public class StudentController {

    // Service ka reference
    private final StudentService studentService;

    // Constructor Injection
    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    // Student save karne wali API
    @PostMapping
    public Student saveStudent(@RequestBody Student student) {

        // Service ko student object bhej rahe hain
        return studentService.saveStudent(student);
    }

    // Saare students laane wali API
    @GetMapping
    public List<Student> getAllStudents() {

        // Service se data lekar return kar rahe hain
        return studentService.getAllStudents();
    }
}