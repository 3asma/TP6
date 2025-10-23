// Fichier: src/main/java/com/example/student_management/services/StudentService.java
package com.example.student_management.services;

import com.example.student_management.entity.Student;
import com.example.student_management.repository.StudentRepository; // ← "repository" (singular)
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Collection;
import java.util.List;
import java.util.Optional;

@Service
public class StudentService {

    @Autowired
    private StudentRepository studentRepository;

    public Student save(Student student) {
        return studentRepository.save(student);
    }

    public boolean delete(int id) {
        if (studentRepository.existsById(id)) {
            studentRepository.deleteById(id);
            return true;
        }
        return false;
    }

    public List<Student> findAll() {
        return studentRepository.findAll();
    }

    public Optional<Student> findById(int id) {
        return studentRepository.findById(id);
    }

    public long countStudents() {
        return studentRepository.count();
    }

    public Collection<Object[]> findNbrStudentByYear() { // ← Changed return type to match repository
        return studentRepository.findNbrStudentByYear();
    }
}