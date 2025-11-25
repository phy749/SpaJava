package com.example.spa;

import org.springframework.boot.SpringApplication;

public class TestSpaApplication {

	public static void main(String[] args) {
		SpringApplication.from(SpaApplication::main).with(TestcontainersConfiguration.class).run(args);
	}

}
