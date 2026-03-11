package com.movie.entity;

import com.fasterxml.jackson.annotation.JsonManagedReference;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Entity
public class BookedSeat {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long bookedid;

    @ManyToOne
    @JoinColumn(name="seatid")
    @JsonManagedReference
    private Seat seat;

    @ManyToOne
    @JoinColumn(name="bookingid")
    @JsonManagedReference
    private Booking booking;

	public BookedSeat() {
		super();
		// TODO Auto-generated constructor stub
	}

	public BookedSeat(Long bookedid, Seat seat, Booking booking) {
		super();
		this.bookedid = bookedid;
		this.seat = seat;
		this.booking = booking;
	}

	public Long getBookedid() {
		return bookedid;
	}

	public void setBookedid(Long bookedid) {
		this.bookedid = bookedid;
	}

	public Seat getSeat() {
		return seat;
	}

	public void setSeat(Seat seat) {
		this.seat = seat;
	}

	public Booking getBooking() {
		return booking;
	}

	public void setBooking(Booking booking) {
		this.booking = booking;
	}

	@Override
	public String toString() {
		return "BookedSeat [bookedid=" + bookedid + "]";
	}

	
    
   

}
