package com.karth.moneyManager.Dto;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ExpenseDto {

private Long id;
	
	private Long categoryId;
	
	private Long profile_id;
	
	private String categoryName;
	
	private String name;
	
	private String icon;
	
	private LocalDate date;
	
	private BigDecimal amount; 
	
	private LocalDateTime createdAt;
	private LocalDateTime updatedAt;
}
