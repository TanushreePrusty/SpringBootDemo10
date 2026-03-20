package org.example.basicsetup10.controller;

import org.example.basicsetup10.entity.Student;
import org.example.basicsetup10.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/students")
public class StudentController {

    @Autowired
    private StudentService service;

    @PostMapping
    public Student saveStudent(@RequestBody Student student) {
        return service.saveStudent(student);
    }

    @GetMapping
    public List<Student> getAllStudents() {
        return service.getAllStudents();
    }

    // Custom APIs
    @GetMapping("/course/{course}")
    public List<Student> getByCourse(@PathVariable String course) {
        return service.getStudentsByCourse(course);
    }

    @GetMapping("/search/{name}")
    public List<Student> searchByName(@PathVariable String name) {
        return service.searchByName(name);
    }

    @GetMapping("/email/{email}")
    public Student getByEmail(@PathVariable String email) {
        return service.getStudentByEmail(email);
    }
}
