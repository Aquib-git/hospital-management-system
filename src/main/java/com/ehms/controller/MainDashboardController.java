package com.ehms.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

/**
 * Main dashboard entry point.
 * <p>
 * Mapped to {@code /dashboard}; {@code /home} is served by {@link UserController}.
 */
@Controller
public class MainDashboardController {
	
	// GET /dashboard - main dashboard page
	@GetMapping("/dashboard")
	public String Home() {
		
		System.out.println("Welcome to Express Hopital Management Maindashboard");
		
		return "maindashboard";
		
		
	}

}
