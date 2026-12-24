package com.ehms.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * Main dashboard entry point.
 * <p>
 * NOTE: annotated with {@code @RestController}, so the returned string is written
 * as the response body instead of resolving the Thymeleaf view.
 */
@RestController
public class MainDashboardController {
	
	// GET /home - landing page (also mapped in UserController -> ambiguous mapping)
	@GetMapping("/home")
	public String Home() {
		
		System.out.println("Welcome to Express Hopital Management Maindashboard");
		
		return "index";
		
		
	}

}
