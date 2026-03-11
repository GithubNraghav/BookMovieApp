package com.movie.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.movie.entity.PaymentOrder;

public interface PaymentOrderRepo extends JpaRepository<PaymentOrder, Long>
{

	PaymentOrder findByRazorpayorderid(String razorpayOrderId);
}
