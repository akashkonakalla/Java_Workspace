package com.akash;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class TestStudent {
	public static void main(String[] args) {

		ApplicationContext context =  new ClassPathXmlApplicationContext("beans.xml");
		
		
		
//		Student s = new Student();
//
//		s.setCourse("jfs");
//		s.setId(1);
//		s.setName("akash");
		
		Student s = (Student)context.getBean("s1");

		System.out.println(s.getCourse());
		System.out.println(s.getId());
	}
}
