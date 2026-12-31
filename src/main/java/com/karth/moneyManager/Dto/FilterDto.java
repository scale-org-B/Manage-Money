package com.karth.moneyManager.Dto;

import java.time.LocalDate;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class FilterDto {

	private LocalDate  startDate;
	private LocalDate endDate;
	private String type;
	private String keyword;
	private String sortField;
	private String sortOrder;
}
