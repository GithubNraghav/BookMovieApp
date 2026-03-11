package com.movie.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.movie.entity.Seat;

public interface SeatRepo  extends JpaRepository<Seat, Long>{

	//List<Seat> findByTheaterId(Long theaterId);
	
}
