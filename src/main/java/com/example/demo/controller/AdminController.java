package com.example.demo.controller;

import java.util.Map;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class AdminController {
	  @GetMapping("/admin/panel")
	    public Map<String, String> adminPanel() {
	        return Map.of(
	            "page", "Admin Panel",
	            "access", "Only ADMIN can view this",
	            "message", "Welcome Admin! You can manage users/settings here."
	        );
	    }
	  @GetMapping("/user/panel")
	    public Map<String, String> userPanel() {
	        return Map.of(
	            "page", "user Panel",
	            "access", "Only user can view this",
	            "message", "Welcome User! You can manage users/settings here."
	        );
	    }


}
