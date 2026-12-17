package com.unit.test.assertions;

import com.unit.test.Student;
import com.unit.test.StudentNotFoundException;
import com.unit.test.StudentService;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class StudentServiceTest {

    @Test
    public void getStudentsTest(){

        StudentService studentService = new StudentService();

        Student student1 = new Student(101, "Janmjay");
        List<Student> studentList = studentService.getStudents();
//        studentService.addStudent(student1);

        boolean actualResult = studentList.isEmpty();

//        assertTrue(actualResult); // type boolean condition

        // Functional Interface -> java8 feature
//        assertTrue(() -> actualResult); // booleanSupplier

        // take parameter as (boolean, message)
//        assertTrue(actualResult, "List of student is Empty");

//        assertTrue(() -> actualResult, "List of student is Empty");

        // supplier functional interface
//        assertTrue(actualResult, () -> "List fo student is Empty");

        assertTrue(() -> actualResult, () -> "List of student is Empty");
    }

    @Test
    public void getStudentsTestUsingAsserFalse(){
        StudentService studentService = new StudentService();

        Student student = new Student(102, "Janmjay");
        List<Student> studentsList = studentService.getStudents();
        studentService.addStudent(student);

        boolean actualResult = studentsList.isEmpty();

        // assertFalse(actualResult);
        // assertFalse(() -> actualResult);
        // assertFalse(actualResult, "List of student is not empty");
        // assertFalse(() -> actualResult, "List of student is not empty");
        // assertFalse(actualResult, () -> "List of student is not Empty");
        assertFalse(() -> actualResult, () -> "List of student is not Empty");
    }


    @Test
    public void getStudentByIdTestAssertNull(){

        StudentService studentService = new StudentService();
        Student student1 = new Student(103, "Janmjay");
        studentService.addStudent(student1);
        Student actualObject = studentService.getStudentById(105);

        // if null -> pass
        // if not null -> fail
        // assertNull(actualObject);
        // assertNull(actualObject, "student object id null");
        // assertNull(actualObject, () -> "student object is null");

    }


    @Test
    public void getStudentByIdTestAsserNotNull(){
        StudentService studentService = new StudentService();
        Student student1 = new Student(104, "Punit");
        studentService.addStudent(student1);

        Student actualObject = studentService.getStudentById(104);

        // assertNotNull(actualObject);
        // assertNotNull(actualObject, "List of student is not null");
        assertNotNull(actualObject, () -> "List of student is not null");
    }

    @Test
    public void getStudentByIdTestAssertEquals(){
        StudentService studentService = new StudentService();
        Student student1 = new Student(1, "Gaurav");
        studentService.addStudent(student1);

        Student actualObject = studentService.getStudentById(1);

        assertEquals(1, actualObject.getId());
        assertEquals("Gaurav", actualObject.getName());
        assertEquals(student1, actualObject);
        assertEquals(actualObject.getId(), 1, "Student id is equal");
        assertEquals(1, actualObject.getId(), "student id is equal");
        assertEquals("Gaurav", actualObject.getName(), "student name is eqqual");
    }

    @Test
    public void getStudentByIdTestAssertNotEquals(){
        StudentService studentService = new StudentService();
        Student student1 = new Student(1, "Gaurav");
        studentService.addStudent(student1);

        Student actualObject = studentService.getStudentById(1);

        assertNotEquals(2, actualObject.getId());
        assertNotEquals("Janmjay", actualObject.getName());
        assertNotEquals(2, actualObject.getId(), "student id is equal");
    }

    @Test
    public void getStudentsByNameTestUsingAssertThrows(){
        StudentService studentService = new StudentService();
        Student student1 = new Student(1, "yugal");
        studentService.addStudent(student1);

        // if throws expected exception -> pass and if not -> it fails
        assertThrows(StudentNotFoundException.class, () -> {
            studentService.getStudentsByName("Punit");
        });

        assertThrows(StudentNotFoundException.class, () -> {
            studentService.getStudentsByName("Janmjay");
        }, "StudentNotFound Exception should be thrown");

        assertThrows(StudentNotFoundException.class, () -> {
            studentService.getStudentsByName("gaurav");
        }, () -> "StudentNotFound Exception should be thrown");
    }


}