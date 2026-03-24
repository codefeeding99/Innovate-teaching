package com.cmr.Registration;

import org.springframework.boot.SpringApplication;

import com.csm.registration.RegistrationApplication;

public class TestRegistrationApplication {

	public static void main(String[] args) {
		SpringApplication.from(RegistrationApplication::main).with(TestcontainersConfiguration.class).run(args);
	}

}
