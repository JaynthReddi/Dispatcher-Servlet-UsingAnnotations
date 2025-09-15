package com.jayanth.techm.annotation;

import org.springframework.stereotype.Component;

@Component
public class ScienceProfessor implements Professor {

	@Override
	public void teach() {
		System.out.println("Hey, My name is James , I will take Science Classes");

	}

}
