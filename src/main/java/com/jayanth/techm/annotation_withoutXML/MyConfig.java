package com.jayanth.techm.annotation_withoutXML;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
// treat as a configuration class and managed by IOC and applicable only class level
public class MyConfig {

	@Bean // only applicable on methods of @configuration classes
	public College collBean() {

		return new College();
	}

	@Bean
	public Dean dean() {
		return new Dean();
	}
}
