package com.faxinapp.faxinapp;

import org.springframework.boot.SpringApplication;

public class TestFaxinappApplication {

	public static void main(String[] args) {
		SpringApplication.from(FaxinappApplication::main).with(TestcontainersConfiguration.class).run(args);
	}

}
