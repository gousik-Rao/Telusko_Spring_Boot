package com.TeluskoSpringBoot.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HomeController {

	@RequestMapping("/")
	public String greet() {
		return "Wilkommen!!";
	}
	
	@RequestMapping("/about")
	public String about() {
		return "Dedication and Hard Work";
	}
}
