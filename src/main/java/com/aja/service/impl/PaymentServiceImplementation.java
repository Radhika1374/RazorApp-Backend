package com.aja.service.impl;



import org.json.JSONObject;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import com.aja.DTO.PaymentRequestDTO;
import com.aja.DTO.PaymentResponseDTO;
import com.aja.repo.PaymentRepository;
import com.aja.service.PaymentService;
import com.razorpay.Order;
import com.razorpay.RazorpayClient;
@Service
public class PaymentServiceImplementation implements PaymentService {
@Autowired
private	PaymentRepository  paymentRepo;

@Value("${razorpay.key-id}")
private String keyId;
@Value("${razorpay.key-secret}")
private String keySecret;
@Autowired

private RazorpayClient razorpayClient;
	
	
@Override
public PaymentResponseDTO createOrder(PaymentRequestDTO request) throws Exception {

    JSONObject options = new JSONObject();
    options.put("amount", request.getAmount() * 100);
    options.put("currency", "INR");
    options.put("receipt", "txn_" + System.currentTimeMillis());

    Order order = razorpayClient.orders.create(options);

    PaymentResponseDTO dto = new PaymentResponseDTO();
    dto.setOrderId(order.get("id"));
    dto.setAmount(request.getAmount());
    dto.setCurrency("INR");
    dto.setStatus(order.get("status"));

    return dto;
}
}
