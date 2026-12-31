package com.karth.moneyManager.Dto;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import com.karth.moneyManager.Entity.CategoryEntity;
import com.karth.moneyManager.Entity.ProfileEntity;

import jakarta.persistence.Column;
import jakarta.persistence.FetchType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class IncomeDto {
    
	
	private Long id;
	
	private Long categoryId;
	
	private String categoryName;
	
	private Long profile_id;
	
	private String name;
	
	private String icon;
	
	private LocalDate date;
	
	private BigDecimal amount;
	
	private LocalDateTime createdAt;
	private LocalDateTime updatedAt;
	
	
	
}
