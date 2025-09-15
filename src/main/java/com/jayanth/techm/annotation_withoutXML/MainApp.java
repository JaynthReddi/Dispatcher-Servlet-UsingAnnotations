package com.jayanth.techm.annotation_withoutXML;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class MainApp {

	public static void main(String[] args) {

		/*
		 * we can use without XML as well for that we can use
		 * AnnotationConfigApplicationContext
		 * 
		 * 
		 * context.scan("com.jayanth.techm"); base packages context.refresh();
		 */

		AnnotationConfigApplicationContext context = new AnnotationConfigApplicationContext(MyConfig.class);

		College college = context.getBean("collBean", College.class);
		college.test();
	}
}
