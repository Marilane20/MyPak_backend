package com.example.myPak;

import com.example.myPak.entities.Role;
import com.example.myPak.entities.Status;
import com.example.myPak.entities.User;
import com.example.myPak.service.UserService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class MyPakApplication {

	public static void main(String[] args) {
		SpringApplication.run(MyPakApplication.class, args);
	}

	@Bean
	CommandLineRunner testSecurity(UserService userService) {
		return args -> {
			// On crée un objet User manuellement
			User dev = new User();
			dev.setNom("Yann Test");
			dev.setEmail("yann@test.com");
			dev.setPassword("123456"); // Mot de passe en clair
			dev.setRole(Role.ROLE_ADMIN);
			dev.setStatus(Status.APPROVED);

			// On appelle ton SERVICE (celui qui crypte)
			userService.saveUser(dev);

			System.out.println("--------------------------------------");
			System.out.println("SUCCÈS : L'utilisateur a été créé !");
			System.out.println("Vérifie maintenant dans pgAdmin !");
			System.out.println("--------------------------------------");
		};
	}


}
