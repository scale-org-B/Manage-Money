package com.karth.moneyManager.Repos;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

import org.springframework.data.domain.Sort;   // ✅ Correct import
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.karth.moneyManager.Entity.ExpenseEntity;

@Repository
public interface ExpenseRepo extends JpaRepository<ExpenseEntity, Long> {

    List<ExpenseEntity> findByProfileIdOrderByDateDesc(Long profileId);

    List<ExpenseEntity> findTop5ByProfileIdOrderByDateDesc(Long profileId);

    @Query("SELECT SUM(e.amount) FROM ExpenseEntity e WHERE e.profile.id = :profileId")
    BigDecimal findTotalExpenseByProfileId(@Param("profileId") Long profileId);

    List<ExpenseEntity> findByProfileIdAndDateBetweenAndNameContainingIgnoreCase(
        Long profileId,
        LocalDate startDate,
        LocalDate endDate,
        String name,
        Sort sort   // ✅ Correct type
    );

    List<ExpenseEntity> findByProfileIdAndDateBetween(
        Long profileId,
        LocalDate startDate,
        LocalDate endDate
    );
    
    List<ExpenseEntity> findByProfileIdAndDate(Long profileId,LocalDate date);
}
