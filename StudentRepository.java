package org.example.basicsetup10.repository;

import org.example.basicsetup10.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface StudentRepository extends JpaRepository<Student, Long> {

    // Custom Query using JPQL
    @Query("SELECT s FROM Student s WHERE s.course = ?1")
    List<Student> findStudentsByCourse(String course);

    // Custom Query using JPQL (name search)
    @Query("SELECT s FROM Student s WHERE s.name LIKE %?1%")
    List<Student> searchStudentsByName(String name);

    // Native SQL Query
    @Query(value = "SELECT * FROM student WHERE email = ?1", nativeQuery = true)
    Student findStudentByEmail(String email);
}
