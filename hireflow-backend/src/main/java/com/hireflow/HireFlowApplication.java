package com.hireflow;                                                // MUST match the folder: src/main/java/com/hireflow

import org.springframework.boot.SpringApplication;                   // the class that starts a Spring Boot app
import org.springframework.boot.autoconfigure.SpringBootApplication; // the "this is a Spring Boot app" annotation

@SpringBootApplication                                               // turns on auto-config + scans com.hireflow and all packages inside it
public class HireFlowApplication {                                   // class name MUST match the file name: HireFlowApplication.java

	public static void main(String[] args) {                         // normal Java starting point
		SpringApplication.run(HireFlowApplication.class, args);      // build the Spring container and start Tomcat
	}

}