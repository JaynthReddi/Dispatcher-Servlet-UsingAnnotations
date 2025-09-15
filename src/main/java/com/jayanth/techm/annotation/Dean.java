package com.jayanth.techm.annotation;

import org.springframework.stereotype.Component;

@Component
public class Dean {

	public Dean() {
		System.out.println("Dean class object is created");
	}

	public void deanInfo() {
		System.out.println("Hi, My name is Mark ");
		System.out.println("I am the Dean of the college ");
	}
}
