package com.movie.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.movie.entity.BookedSeat;

public interface BookedSeatRepo  extends JpaRepository<BookedSeat, Long>{
	
}
