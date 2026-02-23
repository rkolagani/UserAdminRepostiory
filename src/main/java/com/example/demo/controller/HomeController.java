package com.example.demo.controller;

import java.util.Map;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HomeController {
	
	@GetMapping("/public/responsibilities")
	public Map<String, Object> responsibilities() {
		
		System.out.println("Login Coming here");
		
		return Map.of(
				"appliction","Roles Demo Spring Boot APP",
				"responsibilities", new String[] {
						"Authenticate users (username/password)",
		                "Authorize access based on roles (USER, ADMIN)",
		                "Expose endpoints for public, user, and admin access",
		                "Return clear messages explaining role-based access"
		            },
				 "roles", Map.of(
			                "USER", "Can access /user/** endpoints",
			                "ADMIN", "Can access both /user/** and /admin/** endpoints"
			       )
						
				);
		
	}
	
	@GetMapping("/user/dashboard")
    public Map<String, String> userDashboard() {
        return Map.of(
            "page", "User Dashboard",
            "access", "USER or ADMIN can view this",
            "message", "Welcome! This is user-level content."
        );
    }
	
	

}
