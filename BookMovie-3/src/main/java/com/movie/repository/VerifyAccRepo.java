package com.movie.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.movie.entity.VerifyAccount;

public interface VerifyAccRepo extends JpaRepository<VerifyAccount, Long> {

	VerifyAccount findByUsername(String username);
	
}
