package com.example.Student_Mangement_System.Repository;

import com.example.Student_Mangement_System.Entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepo extends JpaRepository<Student,Long> {
}
