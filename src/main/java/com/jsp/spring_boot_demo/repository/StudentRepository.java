package com.jsp.spring_boot_demo.repository;

import com.jsp.spring_boot_demo.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface StudentRepository extends JpaRepository<Student,Integer> {
 //   @Query("select u from Student u where u.name=?1")
    List<Student> findByName(String name) ;
}
