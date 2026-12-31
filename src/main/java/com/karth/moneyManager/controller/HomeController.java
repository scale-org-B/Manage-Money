package com.karth.moneyManager.controller;

import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/")
public class HomeController {

	@GetMapping()
	public String HealthCheck() {
		return "Application is Runing";
	}
	
	@GetMapping("/test")
	public String test() {
		return "jwt validation successfully done";
	}
}
