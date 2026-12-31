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

import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:5173")
@RequestMapping("/expenses")
public class ExpenseControler {

	
	private final ExpenseService es;
	
	@PostMapping
	public ResponseEntity<ExpenseDto> addIn(@RequestBody ExpenseDto dto){
		ExpenseDto savedDto=es.addExpense(dto);
		return ResponseEntity.status(HttpStatus.CREATED).body(savedDto);
	}
	@GetMapping
	public ResponseEntity<List<ExpenseDto>> getIncomes(){
		return ResponseEntity.status(HttpStatus.OK).body(es.getAllExpenses());
	}
	
	@DeleteMapping("/{ExpenseId}")
	public ResponseEntity<Void> deleteExpense(@PathVariable Long ExpenseId){
		es.deleteExpense(ExpenseId);
		return ResponseEntity.noContent().build();
	}
	
}
