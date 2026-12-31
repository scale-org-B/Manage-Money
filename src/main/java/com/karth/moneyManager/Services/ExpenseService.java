package com.karth.moneyManager.Services;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import com.karth.moneyManager.Dto.ExpenseDto;
import com.karth.moneyManager.Entity.CategoryEntity;
import com.karth.moneyManager.Entity.ExpenseEntity;
import com.karth.moneyManager.Entity.ProfileEntity;
import com.karth.moneyManager.Repos.CategoryRepo;
import com.karth.moneyManager.Repos.ExpenseRepo;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ExpenseService {
    
	private final CategoryRepo cr;
	private final ExpenseRepo er;
	private final ProfileService ps;
	
	
	public ExpenseDto addExpense(ExpenseDto dto) {
		ProfileEntity profile=ps.getCurrentProfile();
		CategoryEntity category=   cr.findById(dto.getCategoryId())
				.orElseThrow(()-> new RuntimeException("Category is not found"));
		ExpenseEntity newExpense=toEntity(dto, profile, category);
		er.save(newExpense);
		return toDto(newExpense);
		
	}
	
	private ExpenseEntity toEntity(ExpenseDto dto,ProfileEntity profile,CategoryEntity category) {
		return ExpenseEntity.builder()
				.name(dto.getName())
				.icon(dto.getIcon())
				.amount(dto.getAmount())
				.date(dto.getDate())
				.profile(profile)
				.category(category)
				.build();
	}
	
	private ExpenseDto toDto(ExpenseEntity es) {
		return ExpenseDto.builder()
				.id(es.getId())
				.name(es.getName())
				.icon(es.getIcon())
				.categoryId(es.getCategory()!=null? es.getCategory().getId():null)
				.categoryName(es.getCategory()!=null?es.getCategory().getName():"N/A")
				.profile_id(es.getProfile().getId())
				.amount(es.getAmount())
				.date(es.getDate())
				.createdAt(es.getCreatedAt())
				.updatedAt(es.getUpdatedAt())
				.build();
	}
	
	//retrieve all the expenses for current month based on the start date and end date
	
	public List<ExpenseDto> getAllExpenses(){
		ProfileEntity profile=ps.getCurrentProfile();
		LocalDate now=LocalDate.now();
		LocalDate startDate=now.withDayOfMonth(1);
		LocalDate endDate=now.withDayOfMonth(now.lengthOfMonth());
		List<ExpenseEntity> expenses=er.findByProfileIdAndDateBetween(profile.getId(), startDate, endDate);
		
		return  expenses.stream().map(this::toDto).toList();
	}
	
	
	//delete expense by id for current user
	public void deleteExpense(Long expenseId) {
		ProfileEntity profile=ps.getCurrentProfile();
		ExpenseEntity ex=er.findById(expenseId)
				.orElseThrow(()->new RuntimeException("Expense not found"));
		if(!ex.getProfile().getId().equals(profile.getId())){
			throw new RuntimeException("Unauthorized to delete this expense");
		}
		er.delete(ex);
	}
	
	//get latest 5 expenses for user
	public List<ExpenseDto> getLatest5Expenses(){
		ProfileEntity profile=ps.getCurrentProfile();
		List<ExpenseEntity> ex=er.findTop5ByProfileIdOrderByDateDesc(profile.getId());
        return ex.stream().map(this::toDto).toList();
	}
	
	//get Total expenses of current user
	public BigDecimal getTotal() {
		ProfileEntity profile=ps.getCurrentProfile();
		BigDecimal total=er.findTotalExpenseByProfileId(profile.getId());
		return total !=null?total:BigDecimal.ZERO;
	}
	
	//filter expenses
	public List<ExpenseDto> filterExpense(LocalDate  startDate,LocalDate endDate,String keyword,Sort sort){
		ProfileEntity profile=ps.getCurrentProfile();
		List<ExpenseEntity> lists=er.findByProfileIdAndDateBetweenAndNameContainingIgnoreCase(profile.getId(), startDate, endDate, keyword, sort);
		
		return lists.stream().map(this::toDto).toList();
	}
	
	//notifications
	public List<ExpenseDto> getExpensesUserOnDate(Long pofileId,LocalDate date){
		List<ExpenseEntity> expenses=er.findByProfileIdAndDate(pofileId, date);
		return expenses.stream().map(this::toDto).toList();
	}
	
	
}
