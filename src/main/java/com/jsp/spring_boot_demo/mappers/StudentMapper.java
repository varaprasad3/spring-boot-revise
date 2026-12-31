package com.jsp.spring_boot_demo.mappers;

import com.jsp.spring_boot_demo.dto.StudentDto;
import com.jsp.spring_boot_demo.entity.Student;

public class StudentMapper {
    public static StudentDto mapStudentToStudentDto(Student student) {
        StudentDto studentDto = new StudentDto(student.getId(),
                student.getName(),
                student.getAge(),
                student.getCourse());

        return studentDto;
    }

    public static Student mapStudentDToToStudent(StudentDto studentDto) {
        Student student = new Student(studentDto.getId(),
                studentDto.getName(),
                studentDto.getAge(),
                studentDto.getCourse());

        return student ;
    }
}
