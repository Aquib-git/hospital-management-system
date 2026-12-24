package com.ehms.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

import com.ehms.model.User;

/**
 * User-facing pages: home, login and registration.
 * <p>
 * Uses {@code @Controller} so the returned strings are resolved as Thymeleaf views.
 * Login does not check credentials yet: any submitted user is taken to the dashboard.
 */
@Controller
public class UserController {
	
	
	
	// GET / and GET /home - home page (index)
	@GetMapping({"/", "/home"})
	public String goHome(Model model) {
		
		System.out.println("Welcome to Home page(index) ");
	
		return "index";
		
	}
	
	
	
	// GET /login - shows the login form
	@GetMapping("/login")
	public String showLogin() {
		
		return "Login";
		
	}
	
	// POST /login - binds the submitted user and shows the main dashboard
	@PostMapping("/login")
	public String doLogin(@ModelAttribute User user , Model  model) {
		
		System.out.println("Welcom to your Dash Board");
		
		model.addAttribute("User", user);
	
		return "maindashboard";
		
	}
	
	// POST /Register - registration form submission
	@PostMapping("/Register")
	public String doRegister(@ModelAttribute User user , Model  model) {
		
		System.out.println("Welcom to your Dash Board");
		
		model.addAttribute("User", user);
	
		return "signup";
		
	}

}
