package com.Project.RetailBilling.service;


import java.time.LocalDate;
import java.util.List;


import com.Project.RetailBilling.io.OrderRequest;
import com.Project.RetailBilling.io.OrderResponse;
import com.Project.RetailBilling.io.PaymentVerificationRequest;

public interface OrderService {
	
	OrderResponse createOrder(OrderRequest request);
	
	void deleteOrder(String orderId);
	
	List<OrderResponse> getLatestOrders();
	
	OrderResponse verifyPayment(PaymentVerificationRequest request);
	
	Double sumSalesByDate(LocalDate date);
	
	Long countByOrderDate(LocalDate date);
	
	List<OrderResponse> findRecentOrders();
}
