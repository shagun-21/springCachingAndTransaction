package com.example.StudentsManagement.controller;

import com.example.StudentsManagement.dtos.StudentDto;
import com.example.StudentsManagement.models.Student;
import com.example.StudentsManagement.services.ProfileService;
import com.example.StudentsManagement.services.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/students")
public class StudentController {

    @Autowired
    private StudentService studentService;

    @Autowired
    private ProfileService profileService;

    @GetMapping
    public List<Student> getAll(){
        return studentService.getAllStudents();
    }

    @GetMapping("/{id}")
    public Student getStudentById(@PathVariable Long id){
        return studentService.getStudentById(id);
    }

    @PostMapping
    public Student addStudent(@RequestBody StudentDto studentdto){
        return studentService.createNewStudent(studentdto);
    }

    @PutMapping("/{id}")
    public Student updateStudent(@PathVariable Long id, @RequestBody StudentDto dto){
        return studentService.updateStudent(id,dto);
    }

    @DeleteMapping("/{id}")
    public void deleteStudent(@PathVariable Long id){
         studentService.deleteStudent(id);
    }
}
