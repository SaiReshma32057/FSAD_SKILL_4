package com.klu.SpringConstructorID;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import com.klu.SpringConstructorID.config.AppConfig;
import com.klu.SpringConstructorID.model.Student;

/**
 * Hello world!
 */
public class App {
	
	    private static ApplicationContext context;
		 public static void main(String[] args) {
		        context = new AnnotationConfigApplicationContext(AppConfig.class);
		        Student s = context.getBean(Student.class);
		        s.setId(101);
		        s.setName("Reshma");
		        s.display();
		    }
	
    }    

