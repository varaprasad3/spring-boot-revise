package com.jsp.spring_boot_demo.service;

import com.jsp.spring_boot_demo.dto.StudentDto;

import java.util.List;

public interface StudentService {
    StudentDto saveStudent(StudentDto student) ;

    StudentDto findStudentById(Integer id) ;

    List<StudentDto> findStudentByName(String name) ;

    List<StudentDto> findAllStudents() ;

    StudentDto updateStudent(Integer id, StudentDto studentDto) ;

    StudentDto updateStudentName(Integer id, StudentDto studentDto) ;

    String deleteStudentById(Integer id) ;
}
