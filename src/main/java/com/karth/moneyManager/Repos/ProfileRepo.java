package com.karth.moneyManager.Repos;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.karth.moneyManager.Entity.ProfileEntity;

import lombok.RequiredArgsConstructor;
@Repository
public interface ProfileRepo extends JpaRepository<ProfileEntity, Long>{

	 Optional<ProfileEntity> findByEmail(String email);
	 Optional<ProfileEntity> findByActivationToken(String token);
}
