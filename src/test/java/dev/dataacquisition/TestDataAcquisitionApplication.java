package dev.dataacquisition;

import org.springframework.boot.SpringApplication;

public class TestDataAcquisitionApplication {

	public static void main(String[] args) {
		SpringApplication.from(DataAcquisitionApplication::main).with(TestcontainersConfiguration.class).run(args);
	}

}
