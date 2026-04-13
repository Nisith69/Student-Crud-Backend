package com.StudentCrud.StudentCrud.Repository;

import com.StudentCrud.StudentCrud.Entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepository extends JpaRepository<Student, Integer> {
}
