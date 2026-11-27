package com.olukayode.runnerz;

import com.olukayode.runnerz.run.Location;
import com.olukayode.runnerz.run.Run;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;

@SpringBootApplication
public class Application {

	public static void main(String[] args) {
		SpringApplication.run(Application.class, args);
	}

	@Bean
	CommandLineRunner runner(){
		return args -> {
			Run run = new Run(1,
					"first run",
					LocalDateTime.now(),
					LocalDateTime.now().plus(2, ChronoUnit.HOURS),
					5,
					Location.OUTDOOR);
			System.out.println(run);
		};
	}
}
