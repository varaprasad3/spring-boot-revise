package com.jsp.spring_boot_demo.service.impl;

import com.jsp.spring_boot_demo.dto.StudentDto;
import com.jsp.spring_boot_demo.entity.Student;
import com.jsp.spring_boot_demo.exception.StudentNotFoundException;
import com.jsp.spring_boot_demo.mappers.StudentMapper;
import com.jsp.spring_boot_demo.repository.StudentRepository;
import com.jsp.spring_boot_demo.service.StudentService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class StudentServiceImpl implements StudentService {

    @Autowired
    StudentRepository studentRepository;

    @Override
    public StudentDto saveStudent(StudentDto studentDto) {
        //converted Dto into Student object to save the data
        Student student = StudentMapper.mapStudentDToToStudent(studentDto);
        //save the data in DB
        Student savedStudent = studentRepository.save(student);

        //converting student object into Dto object
        StudentDto savedStudentDto = StudentMapper.mapStudentToStudentDto(savedStudent);

        return savedStudentDto;
    }

    @Override
    @Transactional (readOnly = true)
    @Cacheable(value= "studentbyid", key="#id")
    public StudentDto findStudentById(Integer id) {
        Student student = studentRepository.findById(id).orElseThrow(() -> new StudentNotFoundException("student not found: " + id));

        StudentDto studentDto = StudentMapper.mapStudentToStudentDto(student);
        return studentDto;
    }

    @Override
    public List<StudentDto> findStudentByName(String name) {
        List<Student> students = studentRepository.findByName(name);
        return students.stream().map(std -> StudentMapper.mapStudentToStudentDto(std)).collect(Collectors.toList());
    }

    @Override
    public List<StudentDto> findAllStudents() {
        List<Student> students = studentRepository.findAll();
        return students.stream().map(std -> StudentMapper.mapStudentToStudentDto(std)).collect(Collectors.toList());
    }

    @Override
    public StudentDto updateStudent(Integer id, StudentDto studentDto) {
        Student student = studentRepository.findById(id).orElseThrow(() -> new StudentNotFoundException("student not found: \" + id"));
        student.setName(studentDto.getName());
        student.setAge(studentDto.getAge());
        student.setCourse(studentDto.getCourse());

        Student updatedStudent = studentRepository.save(student);

        StudentDto updatedStudentDto = StudentMapper.mapStudentToStudentDto(updatedStudent);

        return updatedStudentDto;
    }

    @Override
    public StudentDto updateStudentName(Integer id, StudentDto studentDto) {
        Student student = studentRepository.findById(id).orElseThrow(() -> new StudentNotFoundException("student not found: \" + id"));
        student.setName(studentDto.getName());

        Student updatedStudent = studentRepository.save(student);

        StudentDto updatedStudentDto = StudentMapper.mapStudentToStudentDto(updatedStudent);

        return updatedStudentDto;

    }

    @Override
    @Transactional (rollbackFor = Exception.class)
    public String deleteStudentById(Integer id) {
        Student student = studentRepository.findById(id).orElseThrow(() -> new StudentNotFoundException("student not found: \" + id"));

        studentRepository.deleteById(id);

        return "data deleted successfully";
    }

}
