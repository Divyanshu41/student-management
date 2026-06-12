// package com.example.student_management_system.repository;

// import com.example.student_management_system.entity.Student;
// import org.springframework.data.jpa.repository.jpaRepository;

// public interface StudentRepository {
//     extends JpaRepository<Student, Long>{
        
//     }
    
// }


package com.example.student_management_system.repository;

import com.example.student_management_system.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepository
        extends JpaRepository<Student, Long> {

}