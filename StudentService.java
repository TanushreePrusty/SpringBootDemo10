package org.example.basicsetup10.service;

import org.example.basicsetup10.entity.Student;
import org.example.basicsetup10.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {

    @Autowired
    private StudentRepository repo;

    public Student saveStudent(Student student) {
        return repo.save(student);
    }

    public List<Student> getAllStudents() {
        return repo.findAll();
    }

    // Custom methods
    public List<Student> getStudentsByCourse(String course) {
        return repo.findStudentsByCourse(course);
    }

    public List<Student> searchByName(String name) {
        return repo.searchStudentsByName(name);
    }

    public Student getStudentByEmail(String email) {
        return repo.findStudentByEmail(email);
    }
}
