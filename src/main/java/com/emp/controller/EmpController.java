package com.emp.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.emp.model.Emp;
import com.emp.service.EmpService;

import jakarta.servlet.http.HttpSession;

@Controller

public class EmpController {
	
	@Autowired
	private EmpService service;
	
	@GetMapping("/")
	
	public String login() {
		return "login";
	}
	
	@GetMapping("/register")
	
	public String registerPage(Model model){
		model.addAttribute("emp", new Emp());
		return "register";
	}
	
	@PostMapping("/register")
	
	public String register(@ModelAttribute Emp e) {
		service.register(e);
		return "redirect:/";
	}
	
	@PostMapping("/login")
	
	public String login(@RequestParam String email, @RequestParam String password, HttpSession session, Model model) {
		Emp e = service.login(email, password);
		if (e != null) {
			session.setAttribute("empstored", e);
			return "redirect:/dashboard";
		} else {
			model.addAttribute("error", "invalid credentials");
			return "login";
		}
	}
	
	@GetMapping("/dashboard")
	
	public String dashboard(HttpSession session, Model model) {
		Emp e = (Emp)session.getAttribute("empstored");
		if (e == null) {
			return "redirect:/";
		} else {
			model.addAttribute("emp", e);
			return "dashboard";
		}
	}
	
	@GetMapping("/logout")
	
	public String logout(HttpSession session) {
		session.invalidate();
		return "redirect:/";
	}
}
