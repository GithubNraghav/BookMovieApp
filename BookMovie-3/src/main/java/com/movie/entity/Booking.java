package com.movie.entity;

import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;

@Entity
public class Booking {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long bookingid;

    @ManyToOne
    private User user;

    @ManyToOne
    private Movie movie;

    @ManyToOne
    private Theater theater;

    @ManyToOne
    private AddShow show;

    private Double totalPrice;

    private String bookingTime;

    @OneToMany(mappedBy = "booking", cascade = CascadeType.ALL)
    private List<BookedSeat> bookedSeats;

	public Booking() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Booking(Long bookingid, User user, Movie movie, Theater theater, AddShow show, Double totalPrice,
			String bookingTime, List<BookedSeat> bookedSeats) {
		super();
		this.bookingid = bookingid;
		this.user = user;
		this.movie = movie;
		this.theater = theater;
		this.show = show;
		this.totalPrice = totalPrice;
		this.bookingTime = bookingTime;
		this.bookedSeats = bookedSeats;
	}

	public Long getBookingid() {
		return bookingid;
	}

	public void setBookingid(Long bookingid) {
		this.bookingid = bookingid;
	}

	public User getUser() {
		return user;
	}

	public void setUser(User user) {
		this.user = user;
	}

	public Movie getMovie() {
		return movie;
	}

	public void setMovie(Movie movie) {
		this.movie = movie;
	}

	public Theater getTheater() {
		return theater;
	}

	public void setTheater(Theater theater) {
		this.theater = theater;
	}

	public AddShow getShow() {
		return show;
	}

	public void setShow(AddShow show) {
		this.show = show;
	}

	public Double getTotalPrice() {
		return totalPrice;
	}

	public void setTotalPrice(Double totalPrice) {
		this.totalPrice = totalPrice;
	}

	public String getBookingTime() {
		return bookingTime;
	}

	public void setBookingTime(String bookingTime) {
		this.bookingTime = bookingTime;
	}

	public List<BookedSeat> getBookedSeats() {
		return bookedSeats;
	}

	public void setBookedSeats(List<BookedSeat> bookedSeats) {
		this.bookedSeats = bookedSeats;
	}

	@Override
	public String toString() {
		return "Booking [bookingid=" + bookingid + ", user=" + user + ", movie=" + movie + ", theater=" + theater
				+ ", show=" + show + ", totalPrice=" + totalPrice + ", bookingTime=" + bookingTime + ", bookedSeats="
				+ bookedSeats + "]";
	}

	
    
}
