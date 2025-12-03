package com.Project.RetailBilling.controller;

import org.springframework.http.HttpStatus;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.Project.RetailBilling.io.OrderResponse;
import com.Project.RetailBilling.io.PaymentRequest;
import com.Project.RetailBilling.io.PaymentVerificationRequest;
import com.Project.RetailBilling.io.RazorpayOrderResponse;
import com.Project.RetailBilling.service.OrderService;
import com.Project.RetailBilling.service.RazorpayService;

import com.razorpay.RazorpayException;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/payments")
@RequiredArgsConstructor
public class PaymentController {
	
	
	private final RazorpayService razorpayService;
	private final OrderService orderService;
	
	@PostMapping("/create_order")
	@ResponseStatus(HttpStatus.CREATED)
	public RazorpayOrderResponse createRazorpayOrder(@RequestBody PaymentRequest request) throws RazorpayException{
		return razorpayService.createOrder(request.getAmount(), request.getCurrency());
	}

	@PostMapping("/verify")
	public OrderResponse verifyPayment(@RequestBody PaymentVerificationRequest request) {
		return orderService.verifyPayment(request);
	}
}
