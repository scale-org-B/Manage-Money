package com.karth.moneyManager.Services;

import java.util.Map;
import java.util.UUID;

import javax.management.RuntimeErrorException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import com.karth.moneyManager.Dto.AuthDto;
import com.karth.moneyManager.Dto.ProfileDto;
import com.karth.moneyManager.Entity.ProfileEntity;
import com.karth.moneyManager.Repos.ProfileRepo;
import com.karth.moneyManager.util.JwtService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ProfileService {

	private final ProfileRepo pr;
	
	@Autowired
	private EmailService es;
	
	@Autowired
	private JwtService js;
	
	@Autowired
	private AuthenticationManager auth;
	
	@Value("${app.activation.url}")
	private String activeUrl;
	
	
	private BCryptPasswordEncoder Bencoder=new BCryptPasswordEncoder();
	
	public ProfileDto registerProfile(ProfileDto dto) {
		ProfileEntity profile=toEntity(dto);
		profile.setPassword(Bencoder.encode(profile.getPassword()));
		profile.setActivationToken(UUID.randomUUID().toString());
		pr.save(profile);
		String activationLink=activeUrl+"/api/v1.0/activate?token="+profile.getActivationToken();
		String sub="Activate your Money Manager Account";
		String txt="Click on the following link to activate your account: "+activationLink;
		es.sendEmail(profile.getEmail(), sub, txt);
		return toDto(profile);
	}
	private ProfileEntity  toEntity(ProfileDto dto) {
		return ProfileEntity.builder()
				.id(dto.getId())
				.fullName(dto.getFullName())
				.email(dto.getEmail())
				.password(dto.getPassword())
				.profileImg(dto.getProfileImg())
				.createAt(dto.getCreateAt())
				.updatedAt(dto.getUpdatedAt())
				.build();
				
	}
	private ProfileDto toDto(ProfileEntity Pentity) {
		return ProfileDto.builder()
				.id(Pentity.getId())
				.fullName(Pentity.getFullName())
				.email(Pentity.getEmail())
				.profileImg(Pentity.getProfileImg())
				.createAt(Pentity.getCreateAt())
				.updatedAt(Pentity.getUpdatedAt())
				.build();
				
	}
	
	public boolean activateProfile(String token) {
		return pr.findByActivationToken(token)
				.map(profile->{profile.setIsActive(true);
		       pr.save(profile);
		       return true;
		}).orElse(false);
	}
	
	
	public boolean isAccountActive(String email) {
		return pr.findByEmail(email)
				.map(ProfileEntity::getIsActive)
				.orElse(false);
	}
	
	public ProfileEntity getCurrentProfile() {
		Authentication auth= SecurityContextHolder.getContext().getAuthentication();
		String email=auth.getName();
		ProfileEntity profile=pr.findByEmail(auth.getName())
				.orElseThrow(()->new UsernameNotFoundException("Profile not found from this"+auth.getName()));
		return profile;
	}
	
	public ProfileDto getPublicProfile(String email) {
		if(email==null) {
			getCurrentProfile();
		}
		
	ProfileEntity profile=pr.findByEmail(email)
					.orElseThrow(()->new UsernameNotFoundException("Profile not found from this"+email));
			
		
		return toDto(profile);
	}
	public Map<String, Object> anthenticate(AuthDto dto) {
		try {
			auth.authenticate(new UsernamePasswordAuthenticationToken(dto.getEmail(), dto.getPassword()));
			return Map.of(
					"jwt",js.generateToken(dto.getEmail()),
					"user",getPublicProfile(dto.getEmail())
					);
		}
		catch(Exception e){
			throw new RuntimeException("invalid Email or password");
		}
	}	
	
	
	
}
