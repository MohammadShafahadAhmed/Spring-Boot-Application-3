package com.vcube.sbapp04;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

import com.vcube.sbapp04.model.Student;

@SpringBootApplication
public class Sbapp04Application {

	public static void main(String[] args) {
		ApplicationContext context=SpringApplication.run(Sbapp04Application.class, args);
		
		Student st=context.getBean(Student.class);
		
		System.out.println(st.getSid());
		System.out.println(st.getSname());
		
		st.display();

	}

}
