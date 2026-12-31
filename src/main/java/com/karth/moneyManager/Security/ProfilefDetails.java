package com.karth.moneyManager.Security;

import java.util.Collections;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.karth.moneyManager.Entity.ProfileEntity;
import com.karth.moneyManager.Repos.ProfileRepo;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ProfilefDetails implements UserDetailsService {

	@Autowired
	private ProfileRepo pr;
	
	@Override
	public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
		
		ProfileEntity user=pr.findByEmail(email).orElseThrow(()->new UsernameNotFoundException("User not found"));
		
		return User.builder()
				.username(user.getEmail())
				.password(user.getPassword())
				.authorities(Collections.emptyList())
				.build(); 
	}

}
