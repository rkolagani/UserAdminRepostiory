package com.example.demo;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Configuration;

import com.example.demo.entity.UserAccount;
import com.example.demo.repo.UserAccountRepository;

@Configuration
public class DataLoader {
	
	CommandLineRunner seed(UserAccountRepository repo) {
		
		return args -> {
			repo.save(new UserAccount("user","USER"));
			repo.save(new UserAccount("admin","ADMIN"));
		};
		
	}

}
