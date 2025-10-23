package com.example.student_management;

import com.example.student_management.controllers.StudentController;
import com.example.student_management.entity.Student;
import com.example.student_management.services.StudentService;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.util.Arrays;
import java.util.Collection;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@SpringBootTest
class StudentControllerTest {

    @Mock
    private StudentService studentService;

    @InjectMocks
    private StudentController studentController;

    @Test
    void testCreateStudent() {  // Renommé pour matcher le nom dans le controller
        Student student = new Student();
        student.setId(1);
        student.setNom("Mido");

        when(studentService.save(any(Student.class))).thenReturn(student);

        ResponseEntity<Student> response = studentController.createStudent(student);  // createStudent, pas save

        assertEquals(HttpStatus.CREATED, response.getStatusCode());
        assertEquals("Mido", response.getBody().getNom());
    }

    @Test
    void testDeleteStudent() {
        when(studentService.delete(1)).thenReturn(true);
        ResponseEntity<Void> response = studentController.deleteStudent(1);  // deleteStudent, pas delete
        assertEquals(HttpStatus.NO_CONTENT, response.getStatusCode());
    }

    @Test
    void testGetAllStudents() {  // Renommé pour matcher le controller
        Student student1 = new Student();
        student1.setId(1);
        student1.setNom("Student 1");

        Student student2 = new Student();
        student2.setId(2);
        student2.setNom("Student 2");

        when(studentService.findAll()).thenReturn(Arrays.asList(student1, student2));

        ResponseEntity<List<Student>> response = studentController.getAllStudents();  // getAllStudents, pas findAll

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(2, response.getBody().size());
    }

    @Test
    void testCountStudents() {
        when(studentService.countStudents()).thenReturn(10L);
        ResponseEntity<Long> response = studentController.countStudents();  // countStudents, pas countStudent
        assertEquals(10L, response.getBody());
        assertEquals(HttpStatus.OK, response.getStatusCode());
    }

    @Test
    void testGetStudentsByBirthYear() {  // Renommé pour matcher le controller
        Object[] stat1 = new Object[]{2020, 5L};
        Object[] stat2 = new Object[]{2021, 3L};

        when(studentService.findNbrStudentByYear()).thenReturn(Arrays.asList(stat1, stat2));

        ResponseEntity<Collection<Object[]>> response = studentController.getStudentsByBirthYear();  // getStudentsByBirthYear, pas findByYear

        assertEquals(HttpStatus.OK, response.getStatusCode());
        assertEquals(2, response.getBody().size());
    }
}