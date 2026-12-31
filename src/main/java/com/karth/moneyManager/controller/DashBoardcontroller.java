package com.karth.moneyManager.controller;

import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.karth.moneyManager.Services.DashBoardService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/dashboard")
@CrossOrigin(origins = "http://localhost:5173")
@RequiredArgsConstructor
public class DashBoardcontroller {

	private final DashBoardService ds;
	
	@GetMapping
	public ResponseEntity<Map<String, Object>> getDash(){
		return ResponseEntity.ok().body(ds.getDashboardData());
	}
	
}
