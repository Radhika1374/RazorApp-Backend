package com.aja.service;

import com.aja.DTO.PaymentRequestDTO;
import com.aja.DTO.PaymentResponseDTO;
import com.razorpay.Order;

public interface PaymentService {
	
	PaymentResponseDTO createOrder(PaymentRequestDTO request)throws Exception;

//	Order createOrder(Double amount) throws Exception;

	
}
