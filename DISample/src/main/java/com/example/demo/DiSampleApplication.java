package com.example.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import com.example.demo.used.Greet;

@SpringBootApplication
public class DiSampleApplication {

	public static void main(String[] args) {
		SpringApplication.run(DiSampleApplication.class, args)
		.getBean(DiSampleApplication.class).execute();
	}
	
	/** 注入される箇所 */
	@Autowired
	private Greet g;
	
	private void execute() {
		String msg = g.greeting();
		System.out.println(msg);
	}

}
