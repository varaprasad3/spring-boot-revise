package com.jsp.spring_boot_demo.profile.demo;

import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

@Component
@Profile("student")
public class Student {
    public Student() {
        System.out.println("student is instantiated") ;
    }
}
