package com.karth.moneyManager.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.karth.moneyManager.Dto.ExpenseDto;
import com.karth.moneyManager.Dto.IncomeDto;
import com.karth.moneyManager.Services.ExpenseService;
import com.karth.moneyManager.Services.IncomeService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/incomes")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:5173")
public class IncomeController {

	
	private final IncomeService is;
	
	@PostMapping
	public ResponseEntity<IncomeDto> addEx(@RequestBody IncomeDto dto){
		IncomeDto savedDto=is.addIncome(dto);
		return ResponseEntity.status(HttpStatus.CREATED).body(savedDto);
	}
	
	@GetMapping
	public ResponseEntity<List<IncomeDto>> getIncomes(){
		return ResponseEntity.status(HttpStatus.OK).body(is.getAllExpenses());
	}
	
	@DeleteMapping("/{incomeId}")
	public ResponseEntity<Void> deleteExpense(@PathVariable Long incomeId){
		is.deleteIncome(incomeId);
		return ResponseEntity.noContent().build();
	}
}
