package com.ehms.controller;

import java.util.Optional;

import javax.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.ehms.model.User;
import com.ehms.service.UserService;

/**
 * User-facing pages: home, login, registration and logout.
 * <p>
 * Login state is kept in the HTTP session under {@link #SESSION_USER}
 * (the user's display name) and {@link #SESSION_USER_ID}.
 */
@Controller
public class UserController {

	/** Session attribute holding the logged-in user's name. */
	public static final String SESSION_USER = "loggedInUser";

	/** Session attribute holding the logged-in user's id. */
	public static final String SESSION_USER_ID = "loggedInUserId";

	private static final int MIN_PASSWORD_LENGTH = 6;

	@Autowired
	private UserService userService;
	
	
	
	// GET / and GET /home - home page (index)
	@GetMapping({"/", "/home"})
	public String goHome(Model model) {
		
		System.out.println("Welcome to Home page(index) ");
	
		return "index";
		
	}
	
	
	
	// GET /login - shows the login form
	@GetMapping("/login")
	public String showLogin(HttpSession session) {
		
		if (session.getAttribute(SESSION_USER_ID) != null) {
			return "redirect:/dashboard";
		}
		return "Login";
		
	}
	
	// POST /login - checks email and password; on success starts a session and opens the dashboard
	@PostMapping("/login")
	public String doLogin(@RequestParam(defaultValue = "") String email,
			@RequestParam(defaultValue = "") String password,
			HttpSession session, Model model) {
		
		Optional<User> user = userService.authenticate(email, password);
		if (user.isEmpty()) {
			model.addAttribute("error", "Invalid email or password.");
			model.addAttribute("email", email);
			return "Login";
		}

		session.setAttribute(SESSION_USER, user.get().getUserName());
		session.setAttribute(SESSION_USER_ID, user.get().getUser_id());
		return "redirect:/dashboard";
		
	}

	// GET /register - shows the signup form
	@GetMapping("/register")
	public String showRegister() {

		return "signup";

	}
	
	// POST /register - validates the form, creates the account and sends the user to the login page
	@PostMapping("/register")
	public String doRegister(@RequestParam(defaultValue = "") String name,
			@RequestParam(defaultValue = "") String email,
			@RequestParam(defaultValue = "") String password,
			@RequestParam(defaultValue = "") String confirmPassword,
			Model model) {
		
		String error = null;
		if (name.isBlank() || email.isBlank() || password.isEmpty()) {
			error = "All fields are required.";
		} else if (!email.trim().matches("^[^@\\s]+@[^@\\s]+\\.[^@\\s]+$")) {
			error = "Please enter a valid email address.";
		} else if (password.length() < MIN_PASSWORD_LENGTH) {
			error = "Password must be at least " + MIN_PASSWORD_LENGTH + " characters.";
		} else if (!password.equals(confirmPassword)) {
			error = "Passwords do not match.";
		} else if (userService.emailExists(email)) {
			error = "An account with this email already exists.";
		}

		if (error != null) {
			// Keep what the user typed (except passwords) so they can correct it
			model.addAttribute("error", error);
			model.addAttribute("name", name);
			model.addAttribute("email", email);
			return "signup";
		}

		userService.register(name, email, password);
		return "redirect:/login?registered";
		
	}

	// GET /logout - ends the session
	@GetMapping("/logout")
	public String logout(HttpSession session) {

		session.invalidate();
		return "redirect:/login?logout";

	}

}
