package com.jayanth.techm.annotation;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component("collg") // same as <bean>
public class College {

	@Value("IIT Delhi") // it is used for literal dependency
	private String collegeName;

	@Autowired // same as <property ref=""> autowire=byType, injecting object dependency
	private Dean dean;

	@Autowired
	@Qualifier("scienceProfessor") // selecting explicitly we can go for Qualifier
	private Professor professors;

	public College() {
		System.out.println("College class object is created");
	}

	public void test() {
		System.out.println("College class test method is called");
		System.out.println("College Name : " + collegeName + "\n");

		dean.deanInfo();
		professors.teach();
	}
}
