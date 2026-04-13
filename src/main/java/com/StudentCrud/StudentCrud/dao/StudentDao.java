package com.StudentCrud.StudentCrud.dao;

import com.StudentCrud.StudentCrud.Entity.Student;
import com.StudentCrud.StudentCrud.Repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

@Repository
public class StudentDao {

    @Autowired
    private StudentRepository studentRepository;

    public Student saveStudent(Student student) {
        return studentRepository.save(student);
    }

    public Student findById(int id) {
        return studentRepository.findById(id).orElse(null);
    }
}