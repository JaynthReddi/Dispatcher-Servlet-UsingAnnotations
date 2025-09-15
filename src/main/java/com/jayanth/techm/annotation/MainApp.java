package com.jayanth.techm.annotation;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class MainApp {

	public static void main(String[] args) {

		ApplicationContext context = new ClassPathXmlApplicationContext("config.xml");

		/*
		 * we can use without XML as well for that we can use
		 * AnnotationConfigApplicationContext
		 * 
		 * AnnotationConfigApplicationContext context = new
		 * AnnotationConfigApplicationContext();
		 * 
		 * context.scan("com.jayanth.techm");   base packages 
		 * context.refresh();
		 */
		College college = context.getBean("collg", College.class);
		college.test();
	}
}
