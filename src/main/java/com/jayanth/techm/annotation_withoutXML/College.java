package com.jayanth.techm.annotation_withoutXML;

import org.springframework.beans.factory.annotation.Autowired;

public class College {

	@Autowired
	private Dean dean;

	public College() {
		System.out.println("College object is created");
	}

	public void test() {
		System.out.println("college test method is called");
		dean.deanInfo();
	}

	public College(Dean dean) {
		super();
		this.dean = dean;
	}

}
