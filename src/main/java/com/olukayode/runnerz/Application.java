package com.olukayode.runnerz;

import com.olukayode.runnerz.user.User;
import com.olukayode.runnerz.user.UserRestClient;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.util.List;

@SpringBootApplication
public class Application {

	public static void main(String[] args) {

		SpringApplication.run(Application.class, args);
	}

	@Bean
	CommandLineRunner runner(UserRestClient userRestClient) {
		return args -> {
			List<User> users = userRestClient.findAll();
			System.out.println(users);
		};
	}

}
