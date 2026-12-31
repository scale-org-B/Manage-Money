package com.karth.moneyManager.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.karth.moneyManager.Dto.CategoryDto;
import com.karth.moneyManager.Services.CategoryService;

import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:5173")
@RequestMapping("/categories")
public class CategoryController {

	private final CategoryService cservice;
	
	@PostMapping
	public ResponseEntity<CategoryDto> saveCategory(@RequestBody CategoryDto dto){
	CategoryDto savedDto=cservice.saveCategory(dto);
	return ResponseEntity.status(HttpStatus.CREATED).body(savedDto);
		
	}
	
	@GetMapping
	public ResponseEntity<List<CategoryDto>> getCates(){
		List<CategoryDto> cates=cservice.getCategories();
		return ResponseEntity.status(HttpStatus.OK).body(cates);
	}
	
	@GetMapping("/{type}")
	public ResponseEntity<List<CategoryDto>> getCatesByType(@PathVariable String type){
		List<CategoryDto> cates=cservice.getCatesByType(type);
		return ResponseEntity.status(HttpStatus.OK).body(cates);
	}
	
	@PutMapping("/{id}")
	public ResponseEntity<CategoryDto> updatecate(@PathVariable Long id,@RequestBody CategoryDto dto){
		CategoryDto cd=cservice.updateCate(id, dto);
		return ResponseEntity.status(HttpStatus.OK).body(cd);
	}
	
}
