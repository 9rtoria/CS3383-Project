package com.project3383;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class Project3383Application {

	public static void main(String[] args) throws IOException {
		// The SQLite URL is jdbc:sqlite:data/project3383.db and SQLite will not
		// create the parent folder, so a release that is unzipped on its own
		// (without the checked-in data/ directory) fails at startup. Create the
		// folders before the datasource and Flyway are initialised.
		Files.createDirectories(Path.of("data", "attachments"));
		SpringApplication.run(Project3383Application.class, args);
	}

}
