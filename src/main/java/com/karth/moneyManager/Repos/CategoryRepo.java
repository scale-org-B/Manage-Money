package com.karth.moneyManager.Repos;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.karth.moneyManager.Entity.CategoryEntity;

@Repository
public interface CategoryRepo  extends JpaRepository<CategoryEntity, Long>{
	// select * from tbl-categories  where profile_id=?
	List<CategoryEntity>  findByProfileId(Long profileId);
	
	Optional<CategoryEntity> findByIdAndProfileId(Long id,Long profileId);
	
	
	List<CategoryEntity> findByTypeAndProfileId(String type,Long profileId);

           Boolean  existsByNameAndProfileId(String name,Long profileId);
}
