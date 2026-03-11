package com.movie.service;


import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import com.movie.entity.PaymentOrder;
import com.movie.repository.PaymentOrderRepo;
import com.razorpay.Order;
import com.razorpay.RazorpayClient;
import com.razorpay.RazorpayException;

import jakarta.annotation.PostConstruct;

@Service
public class RazorpayService {

    @Autowired
    private PaymentOrderRepo orderRepo;

    @Value("${razorpay.key.id}")
    private String razorpaykey;
    @Value("${razorpay.key.secret}")
    private String razorpaysecret;

    private RazorpayClient razorpayClient;

    @PostConstruct
    public void init() throws RazorpayException {
        this.razorpayClient = new RazorpayClient(razorpaykey, razorpaysecret);
    }

    // place order on Razorpay
    public PaymentOrder placeOrder(PaymentOrder paymentorder) throws RazorpayException {

        System.out.println(paymentorder);

        JSONObject jsonObj = new JSONObject();
        jsonObj.put("amount", paymentorder.getAmount()); // amount in paise
        jsonObj.put("currency", "INR");
        jsonObj.put("receipt", paymentorder.getEmail());

        Order orderPlaced = razorpayClient.orders.create(jsonObj); 
        /* this is what places the paymentorder on Razorpay servers 
         * and returns object of Order class(coming from razorpay) represents the order created on Razorpay servers, and it contains all the details about that order*/

        paymentorder.setRazorpayorderid(orderPlaced.get("id"));
        paymentorder.setOrderstatus(orderPlaced.get("status")); // created
        orderRepo.save(paymentorder);   // it will save

        return paymentorder;
    }

    // update payment after successful Razorpay payment  
    public PaymentOrder confirmPayment(String razorpayOrderId, String razorpayPaymentId) {

        PaymentOrder order = orderRepo.findByRazorpayorderid(razorpayOrderId);
        order.setRazorpaypaymentid(razorpayPaymentId);
        order.setOrderstatus("paid");
        orderRepo.save(order);

        return order;
    }
}
