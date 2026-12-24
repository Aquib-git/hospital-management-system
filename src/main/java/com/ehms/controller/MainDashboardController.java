package com.ehms.controller;

import javax.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.ehms.service.DashboardService;

/**
 * Main dashboard entry point.
 * <p>
 * Only for logged-in users: without a session the request is redirected to {@code /login}.
 * The figures, charts and tables come from {@link DashboardService}.
 */
@Controller
public class MainDashboardController {

	@Autowired
	private DashboardService dashboardService;
	
	// GET /dashboard - main dashboard page with live figures (login required)
	@GetMapping("/dashboard")
	public String Home(HttpSession session, Model model) {
		
		Object userName = session.getAttribute(UserController.SESSION_USER);
		if (userName == null) {
			return "redirect:/login";
		}

		model.addAttribute("userName", userName);
		dashboardService.fillModel(model);
		return "maindashboard";
		
	}

}
