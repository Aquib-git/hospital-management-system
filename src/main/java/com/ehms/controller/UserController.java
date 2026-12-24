package com.ehms.controller;

import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ehms.model.User;

/**
 * User-facing pages: home, login and registration.
 * <p>
 * NOTE: work in progress - see README "Known issues" (duplicate method signature,
 * duplicate {@code /home} mapping, {@code @RestController} instead of {@code @Controller}).
 */
@RestController
public class UserController {
	
	
	
	// GET /home - home page (index)
	@GetMapping("/home")
	public String goHome(Model model) {
		
		System.out.println("Welcome to Home page(index) ");
	
		return "index";
		
	}
	
	
	
	// GET /login - binds the submitted user and shows the main dashboard
	@GetMapping("/login")
	public String doLogin(@ModelAttribute User user , Model  model) {
		
		System.out.println("Welcom to your Dash Board");
		
		model.addAttribute("User", user);
	
		return "maindashboard";
		
	}
	
	// POST /Register - registration form submission
	@PostMapping("/Register")
	public String doLogin(@ModelAttribute User user , Model  model) {
		
		System.out.println("Welcom to your Dash Board");
		
		model.addAttribute("User", user);
	
		return "signup";
		
	}

}