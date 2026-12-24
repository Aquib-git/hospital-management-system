package com.ehms.controller;

import javax.servlet.http.HttpSession;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

/**
 * Main dashboard entry point.
 * <p>
 * Only for logged-in users: without a session the request is redirected to {@code /login}.
 */
@Controller
public class MainDashboardController {
	
	// GET /dashboard - main dashboard page (login required)
	@GetMapping("/dashboard")
	public String Home(HttpSession session, Model model) {
		
		Object userName = session.getAttribute(UserController.SESSION_USER);
		if (userName == null) {
			return "redirect:/login";
		}

		model.addAttribute("userName", userName);
		return "maindashboard";
		
	}

}
