package com.movie.entity;


import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;

import java.time.LocalDateTime;

import com.movie.entity.Booking;

@Entity
public class PaymentOrder {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long payid;

    @ManyToOne
    private Booking booking;  // link payment to booking

    private String email; // user email for receipt
    private double amount;
    private String currency = "INR";

    private String razorpayorderid;   // Razorpay order id
    private String razorpaypaymentid; // Razorpay payment id (after payment)
    private String orderstatus;       // e.g., created, paid, failed
    private String orderTime;
    
	public PaymentOrder() {
		super();
		// TODO Auto-generated constructor stub
	}

	public PaymentOrder(Long payid, Booking booking, String email, double amount, String currency,
			String razorpayorderid, String razorpaypaymentid, String orderstatus, String orderTime) {
		super();
		this.payid = payid;
		this.booking = booking;
		this.email = email;
		this.amount = amount;
		this.currency = currency;
		this.razorpayorderid = razorpayorderid;
		this.razorpaypaymentid = razorpaypaymentid;
		this.orderstatus = orderstatus;
		this.orderTime = orderTime;
	}

	public Long getPayid() {
		return payid;
	}

	public void setPayid(Long payid) {
		this.payid = payid;
	}

	public Booking getBooking() {
		return booking;
	}

	public void setBooking(Booking booking) {
		this.booking = booking;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public double getAmount() {
		return amount;
	}

	public void setAmount(double amount) {
		this.amount = amount;
	}

	public String getCurrency() {
		return currency;
	}

	public void setCurrency(String currency) {
		this.currency = currency;
	}

	public String getRazorpayorderid() {
		return razorpayorderid;
	}

	public void setRazorpayorderid(String razorpayorderid) {
		this.razorpayorderid = razorpayorderid;
	}

	public String getRazorpaypaymentid() {
		return razorpaypaymentid;
	}

	public void setRazorpaypaymentid(String razorpaypaymentid) {
		this.razorpaypaymentid = razorpaypaymentid;
	}

	public String getOrderstatus() {
		return orderstatus;
	}

	public void setOrderstatus(String orderstatus) {
		this.orderstatus = orderstatus;
	}

	public String getOrderTime() {
		return orderTime;
	}

	public void setOrderTime(String orderTime) {
		this.orderTime = orderTime;
	}

	@Override
	public String toString() {
		return "PaymentOrder [payid=" + payid + ", booking=" + booking + ", email=" + email + ", amount=" + amount
				+ ", currency=" + currency + ", razorpayorderid=" + razorpayorderid + ", razorpaypaymentid="
				+ razorpaypaymentid + ", orderstatus=" + orderstatus + ", orderTime=" + orderTime + "]";
	}

    
    
    

}