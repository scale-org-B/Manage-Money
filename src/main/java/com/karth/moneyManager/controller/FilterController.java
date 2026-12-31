package com.karth.moneyManager.controller;

import java.time.LocalDate;

import org.springframework.data.domain.Sort;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.karth.moneyManager.Dto.FilterDto;
import com.karth.moneyManager.Services.ExpenseService;
import com.karth.moneyManager.Services.IncomeService;

import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:5173")
@RequestMapping("/filter")
public class FilterController {

	private final ExpenseService es;
	private final IncomeService is;
	
	@PostMapping
	public ResponseEntity<?> filterTransaction(@RequestBody FilterDto dto){
		LocalDate startDate=dto.getStartDate()!=null?dto.getStartDate():LocalDate.MIN;
		LocalDate endDate=dto.getEndDate()!=null? dto.getEndDate():LocalDate.now();
		String Keyword=dto.getKeyword()!=null?dto.getKeyword():"";
		String sortFiled=dto.getSortField()!=null?dto.getSortField():"date";
		Sort.Direction direction="desc".equalsIgnoreCase(dto.getSortOrder())?Sort.Direction.DESC:Sort.Direction.ASC;
		Sort sort=Sort.by(direction,sortFiled);
		if(dto.getType().equalsIgnoreCase("income")) {
			return ResponseEntity.ok().body( is.filterIncome(startDate, endDate, Keyword, sort));
		}
		else if(dto.getType().equalsIgnoreCase("expense")) {
			return ResponseEntity.ok().body(es.filterExpense(startDate, endDate, Keyword, sort));
		}
		else {
			return ResponseEntity.badRequest().body("Invalid type ,Must be 'income' Or 'expense'");
		}
		
	}
}
