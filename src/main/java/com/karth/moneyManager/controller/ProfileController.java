package com.karth.moneyManager.controller;

import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.karth.moneyManager.Dto.AuthDto;
import com.karth.moneyManager.Dto.ProfileDto;
import com.karth.moneyManager.Services.ProfileService;

import lombok.RequiredArgsConstructor;

@RestController
@CrossOrigin(origins = "http://localhost:5173")
@RequiredArgsConstructor
public class ProfileController {

	private final ProfileService service;
	
	@PostMapping("/register")
	public ResponseEntity<ProfileDto> register(@RequestBody ProfileDto dto){
		ProfileDto Rprofile=service.registerProfile(dto);
		
		return ResponseEntity.status(HttpStatus.CREATED).body(Rprofile);
	}
	
	@GetMapping("/activate")
	public ResponseEntity<String> activateProfie(@RequestParam String token){
		boolean isActivated=service.activateProfile(token);
		if(isActivated) {
			return ResponseEntity.ok("Profile is Activated successfully!");
		}
		else {
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Activation token not Found or already in Use");
		}
	}
	
	
	@PostMapping("/login")
	public ResponseEntity<Map<String, Object>> login(@RequestBody AuthDto dto){
		try {
			if(!service.isAccountActive(dto.getEmail())) {
				return ResponseEntity.status(HttpStatus.FORBIDDEN).body(Map.of(
						"message","Account is not active .Please Activate your account"
						));
			}
			
			Map<String,Object> response=service.anthenticate(dto);
			return ResponseEntity.ok(response );
		}
		catch(Exception e) {
			return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(
					Map.of("message",e.getMessage())
					);
		}
	}
}
