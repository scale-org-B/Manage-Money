package com.karth.moneyManager.Services;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.Stream;

import org.springframework.stereotype.Service;

import com.karth.moneyManager.Dto.ExpenseDto;
import com.karth.moneyManager.Dto.IncomeDto;
import com.karth.moneyManager.Dto.RecentTransactionalDto;
import com.karth.moneyManager.Entity.IncomeEntity;
import com.karth.moneyManager.Entity.ProfileEntity;

import jakarta.mail.search.ReceivedDateTerm;
import lombok.RequiredArgsConstructor;
  
@Service 
@RequiredArgsConstructor
public class DashBoardService {

	private final IncomeService is;
	private final ExpenseService es;
	private final ProfileService ps;
	
	public Map<String, Object> getDashboardData() {
	    ProfileEntity profile = ps.getCurrentProfile();
	    Map<String, Object> returnValues = new LinkedHashMap<>();

	    List<IncomeDto> latestIncomes = is.getLatest5Incomes();
	    List<ExpenseDto> latestExpenses = es.getLatest5Expenses();

	    // Merge incomes and expenses into one stream
	    List<RecentTransactionalDto> combinedStream = Stream.concat(
	        latestIncomes.stream().map(income ->
	            RecentTransactionalDto.builder()
	                .id(income.getId())
	                .profile_id(profile.getId())
	                .amount(income.getAmount())
	                .icon(income.getIcon())
	                .name(income.getName())
	                .date(income.getDate())
	                .createdAt(income.getCreatedAt())
	                .updatedAt(income.getUpdatedAt())
	                .type("income")
	                .build()
	        ),
	        latestExpenses.stream().map(ex ->
	            RecentTransactionalDto.builder()
	                .id(ex.getId())
	                .profile_id(profile.getId())
	                .amount(ex.getAmount())
	                .icon(ex.getIcon())
	                .name(ex.getName())
	                .date(ex.getDate())
	                .createdAt(ex.getCreatedAt())
	                .updatedAt(ex.getUpdatedAt())
	                .type("expense")
	                .build()))
	    		    .sorted((a,b)->{
	    		    	int cmp=b.getDate().compareTo(a.getDate());
	    		    	if(cmp==0 && a.getCreatedAt()!=null && b.getCreatedAt()!=null) {
	    		    		return b.getCreatedAt().compareTo(a.getCreatedAt());
	    		    	}
	    		    	return cmp;
	    		    }).collect(Collectors.toList());
	    
	  
	    returnValues.put("latestIncomes", latestIncomes);
	    returnValues.put("latestExpenses", latestExpenses);
	    returnValues.put("totalBalance", is.getTotal().subtract(es.getTotal()));
	    returnValues.put("totalIncomes", is.getTotal());
	    returnValues.put("totalExpense", es.getTotal());
	    returnValues.put("recentTransactions", combinedStream);
	    
	    return returnValues;
	    

	    
	  
	}

}
