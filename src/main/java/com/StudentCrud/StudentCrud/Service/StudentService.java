package com.StudentCrud.StudentCrud.Service;


import com.StudentCrud.StudentCrud.Entity.Student;
import com.StudentCrud.StudentCrud.Repository.StudentRepository;
import com.StudentCrud.StudentCrud.dao.StudentDao;
import com.StudentCrud.StudentCrud.dto.StdResponseStructure;
import lombok.Setter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class StudentService {


    @Autowired
    private StudentDao studentDao;


    public ResponseEntity<StdResponseStructure<Student>> saveStudent(Student student){
        Student s = studentDao.saveStudent(student);
        StdResponseStructure<Student> rs = new StdResponseStructure<>();
        rs.setStatusCode(HttpStatus.OK.value());
        rs.setData(s);
        rs.setMessage("Student saved successfully");


        return new ResponseEntity<>(rs, HttpStatus.OK);
    }

    public ResponseEntity<StdResponseStructure<Student>> findById(int id) {

        Student s = studentDao.findById(id);

        StdResponseStructure<Student> rs = new StdResponseStructure<>();

        if (s != null) {
            rs.setStatusCode(HttpStatus.OK.value());
            rs.setData(s);
            rs.setMessage("Student found");
            return new ResponseEntity<>(rs, HttpStatus.OK);
        } else {
            rs.setStatusCode(HttpStatus.NOT_FOUND.value());
            rs.setMessage("Student not found");
            rs.setData(null);
            return new ResponseEntity<>(rs, HttpStatus.NOT_FOUND);
        }
    }

}
