package com.movie.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.movie.entity.Booking;

public interface BookingRepo  extends JpaRepository<Booking, Long>{
	

}
