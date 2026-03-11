package com.movie.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.movie.entity.Theater;

public interface AddTheaterRepo extends JpaRepository<Theater, Long> {
	
}