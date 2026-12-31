package com.jsp.spring_boot_demo.exception;


public class StudentNotFoundException extends RuntimeException{

    private String message ;

    public StudentNotFoundException(String message) {
        super(message) ;
        this.message=message ;
    }
}
