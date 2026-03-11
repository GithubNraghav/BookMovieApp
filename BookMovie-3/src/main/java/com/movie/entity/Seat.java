package com.movie.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Entity
public class Seat {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long seatid;

    private String seatNumber;

    private String seatType; // REGULAR / PREMIUM

    @ManyToOne
    @JoinColumn(name="theaterid")
    private Theater theater;

	public Seat() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Seat(Long seatid, String seatNumber, String seatType, Theater theater) {
		super();
		this.seatid = seatid;
		this.seatNumber = seatNumber;
		this.seatType = seatType;
		this.theater = theater;
	}

	public Long getSeatid() {
		return seatid;
	}

	public void setSeatid(Long seatid) {
		this.seatid = seatid;
	}

	public String getSeatNumber() {
		return seatNumber;
	}

	public void setSeatNumber(String seatNumber) {
		this.seatNumber = seatNumber;
	}

	public String getSeatType() {
		return seatType;
	}

	public void setSeatType(String seatType) {
		this.seatType = seatType;
	}

	public Theater getTheater() {
		return theater;
	}

	public void setTheater(Theater theater) {
		this.theater = theater;
	}

	@Override
	public String toString() {
		return "Seat [seatid=" + seatid + ", seatNumber=" + seatNumber + ", seatType=" + seatType + ", theater="
				+ theater + "]";
	}

	
    
}