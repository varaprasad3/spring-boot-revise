package com.jsp.spring_boot_demo.controller;

import com.jsp.spring_boot_demo.dto.StudentDto;
import com.jsp.spring_boot_demo.entity.Student;
import com.jsp.spring_boot_demo.service.StudentService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.RequestEntity;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/students")
@Tag(name="Student controller" ,
description = "APIs releated to students")
public class StudentController {

    @Autowired
    StudentService studentService;

    @Value("${spring.boot.demo.db}")
    private String db ;

    @PostMapping
    @Operation(
            summary = "save student" ,
            description = "Saves student details"
    )
    public ResponseEntity<StudentDto> saveStudent(@RequestBody StudentDto studentDto) {
        StudentDto savedStudent = studentService.saveStudent(studentDto);
        return new ResponseEntity<>(savedStudent, HttpStatus.CREATED);
    }

    @GetMapping("/{id}")
    @Operation(
            summary = "find student" ,
            description = "Retrieves student details"
    )
    public ResponseEntity<StudentDto> findStudentById(@PathVariable int id) {
        StudentDto studentDto = studentService.findStudentById(id);
        return new ResponseEntity<>(studentDto, HttpStatus.OK);
    }

    @GetMapping(params = "name")
    public ResponseEntity<List<StudentDto>> findStudentByName(@RequestParam("name") String name) {
        List<StudentDto> studentDtos = studentService.findStudentByName(name);
        return new ResponseEntity<>(studentDtos, HttpStatus.OK);
    }

    @GetMapping(params = "!name")
    public ResponseEntity<List<StudentDto>> findAllStudents() {
        List<StudentDto> studentDtos = studentService.findAllStudents();
        return new ResponseEntity<>(studentDtos, HttpStatus.OK);
    }

    @PutMapping("/{id}")
    public ResponseEntity<StudentDto> updateStudent(@PathVariable("id") int studentId, @RequestBody StudentDto studentDto) {
        StudentDto updatedStudentDto = studentService.updateStudent(studentId, studentDto);
        return ResponseEntity.ok(updatedStudentDto);
    }

    @PatchMapping("/{id}")
    public ResponseEntity<StudentDto> updateStudentName(@PathVariable("id") int studentId, @RequestBody StudentDto studentDto) {
        StudentDto updatedStudentDto = studentService.updateStudentName(studentId, studentDto);
        return ResponseEntity.ok(updatedStudentDto);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteStudent(@PathVariable Integer id) {
        String message = studentService.deleteStudentById(id) ;
        return ResponseEntity.ok(message) ;
    }

    @GetMapping("/db")
    public String geDbName() {
        return db ;
    }
}
