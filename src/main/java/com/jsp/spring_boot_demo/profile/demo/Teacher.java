package com.jsp.spring_boot_demo.profile.demo;

import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

@Component
@Profile("teacher")
public class Teacher {
    public Teacher() {
        System.out.println("teacher is instantiated") ;
    }
}
