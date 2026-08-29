package com.spring.main;



import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.spring.model.Address2;
import com.spring.model.Employee;

public class Main {

    public static void main(String[] args) {

        ApplicationContext context =new AnnotationConfigApplicationContext("com.spring.model");
        Employee emp = context.getBean(Employee.class);
        System.out.println(emp);
        
        
        
        

    }
}