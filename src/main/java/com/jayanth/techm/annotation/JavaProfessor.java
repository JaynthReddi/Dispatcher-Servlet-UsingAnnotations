package com.jayanth.techm.annotation;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;

@Component
@Primary // default
// when ever we have same qualified bean we need give more specific we can go for primary annotation
public class JavaProfessor implements Professor {

	@Override
	public void teach() {
		System.out.println("Hey, My name is Andrew , I will take Java Classes");
	}

}
