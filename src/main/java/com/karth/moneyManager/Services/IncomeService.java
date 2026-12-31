package com.karth.moneyManager.Services;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import com.karth.moneyManager.Dto.ExpenseDto;
import com.karth.moneyManager.Dto.IncomeDto;
import com.karth.moneyManager.Entity.CategoryEntity;
import com.karth.moneyManager.Entity.ExpenseEntity;
import com.karth.moneyManager.Entity.IncomeEntity;
import com.karth.moneyManager.Entity.ProfileEntity;
import com.karth.moneyManager.Repos.CategoryRepo;
import com.karth.moneyManager.Repos.ExpenseRepo;
import com.karth.moneyManager.Repos.Incomerepo;

import lombok.Data;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class IncomeService {
	private final CategoryRepo cr;
	private final Incomerepo er;
	private final ProfileService ps;
	
	
	public IncomeDto addIncome(IncomeDto dto) {
		ProfileEntity profile=ps.getCurrentProfile();
		CategoryEntity category=   cr.findById(dto.getCategoryId())
				.orElseThrow(()-> new RuntimeException("Category is not found"));
		IncomeEntity newExpense=toEntity(dto, profile, category);
		er.save(newExpense);
		return toDto(newExpense);
		
	}
	
	
	
	private IncomeEntity toEntity(IncomeDto dto,ProfileEntity profile,CategoryEntity category) {
		return IncomeEntity.builder()
				.name(dto.getName())
				.icon(dto.getIcon())
				.amount(dto.getAmount())
				.date(dto.getDate())
				.profile(profile)
				.category(category)
				.build(); 
	}
	
	private IncomeDto toDto(IncomeEntity es) {
		return IncomeDto.builder()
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
	
	public List<IncomeDto> getAllExpenses(){
		ProfileEntity profile=ps.getCurrentProfile();
		LocalDate now=LocalDate.now();
		LocalDate startDate=now.withDayOfMonth(1);
		LocalDate endDate=now.withDayOfMonth(now.lengthOfMonth());
		List<IncomeEntity> incomes=er.findByProfileIdAndDateBetween(profile.getId(), startDate, endDate);
		
		return  incomes.stream().map(this::toDto).toList();
	}
	
	public void deleteIncome(Long incomeId) {
		ProfileEntity profile=ps.getCurrentProfile();
		IncomeEntity ex=er.findById(incomeId)
				.orElseThrow(()->new RuntimeException("Income not found"));
		if(!ex.getProfile().getId().equals(profile.getId())){
			throw new RuntimeException("Unauthorized to delete this Income");
		}
		er.delete(ex);
	}
	
	//get latest 5 incomes for user
		public List<IncomeDto> getLatest5Incomes(){
			ProfileEntity profile=ps.getCurrentProfile();
			List<IncomeEntity> ex=er.findTop5ByProfileIdOrderByDateDesc(profile.getId());
	        return ex.stream().map(this::toDto).toList();
		}
		
		//get Total incomes of current user
		public BigDecimal getTotal() {
			ProfileEntity profile=ps.getCurrentProfile();
			BigDecimal total=er.findTotalIncomeByProfileId(profile.getId());
			return total !=null?total:BigDecimal.ZERO;
		}
		
		//filter incomes
		public List<IncomeDto> filterIncome(LocalDate  startDate,LocalDate endDate,String keyword,Sort sort){
			ProfileEntity profile=ps.getCurrentProfile();
			List<IncomeEntity> lists=er.findByProfileIdAndDateBetweenAndNameContainingIgnoreCase(profile.getId(), startDate, endDate, keyword, sort);
			
			return lists.stream().map(this::toDto).toList();
		}
}
