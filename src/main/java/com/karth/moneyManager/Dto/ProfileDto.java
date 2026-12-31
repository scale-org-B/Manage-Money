package com.karth.moneyManager.Dto;

import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ProfileDto {

	
	private Long id;
	private String fullName;
	private String email;
	private String password;
	private String profileImg;
	private LocalDateTime createAt;
	private LocalDateTime updatedAt;
}
