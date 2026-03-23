package com.Aditya.implementation.controller.implementation.controller;

import com.Aditya.implementation.controller.implementation.model.User;
import com.Aditya.implementation.controller.implementation.repository.UserRepository;
import com.Aditya.implementation.controller.implementation.service.TurfService;
import com.Aditya.implementation.controller.implementation.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
public class AuthController {

	@Autowired
	private UserService userService;

	@Autowired
	private TurfService turfService;

	@GetMapping({"", "/", "/home"})
	public String home(Model model) {
		model.addAttribute("turfs", turfService.getAllTurfs());
		return "home";
	}

	@GetMapping("/turfs")
	public String turfs(@RequestParam(required = false) String sport, Model model) {
		if (sport != null && !sport.isBlank() && !sport.equals("ALL")) {
			model.addAttribute("turfs", turfService.getTurfsBySport(sport));
			model.addAttribute("selectedSport", sport);
		} else {
			model.addAttribute("turfs", turfService.getAllTurfs());
			model.addAttribute("selectedSport", "ALL");
		}
		return "turfs";
	}

	@GetMapping("/register")
	public String register() {
		return "register";
	}

	@PostMapping("/register")
	public String registerUser(@RequestParam String username,
							   @RequestParam String password,
							   @RequestParam String fullName,
							   @RequestParam Long mobileNo,
							   @RequestParam(defaultValue = "CUSTOMER") String role) {
		userService.registerUser(username, password, mobileNo, fullName, role);
		return "redirect:/login";
	}

	@GetMapping("/login")
	public String login() {
		return "login";
	}

	@Autowired
	private UserRepository userRepository;

	@GetMapping("/debug-users")
	@ResponseBody
	public String debugUsers() {
		StringBuilder sb = new StringBuilder();
		for (User u : userRepository.findAll()) {
			sb.append(u.getUsername()).append(" : ").append(u.getPassword()).append("\n");
		}
		return sb.toString();
	}
}

