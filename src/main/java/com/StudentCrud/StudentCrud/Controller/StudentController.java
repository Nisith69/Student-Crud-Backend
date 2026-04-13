package com.StudentCrud.StudentCrud.Controller;

import com.StudentCrud.StudentCrud.Entity.Student;
import com.StudentCrud.StudentCrud.Service.StudentService;
import com.StudentCrud.StudentCrud.dto.StdResponseStructure;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("/students")
@CrossOrigin(origins = "http://localhost:5173/")
public class StudentController {

    @Autowired
    private StudentService studentService;

    // SAVE STUDENT
    @PostMapping
    public ResponseEntity<StdResponseStructure<Student>> saveStudent(@RequestBody Student student) {
        return studentService.saveStudent(student);
    }

    // GET STUDENT BY ID
    @GetMapping("/{id}")
    public ResponseEntity<StdResponseStructure<Student>> findById(@PathVariable int id) {
        return studentService.findById(id);
    }
}