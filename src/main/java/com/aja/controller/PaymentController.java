package com.aja.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.aja.DTO.PaymentRequestDTO;
import com.aja.DTO.PaymentResponseDTO;
import com.aja.service.impl.EmailServiceImplementation;
import com.aja.service.impl.PaymentServiceImplementation;

@RestController
@RequestMapping("/api/payments")
public class PaymentController {
@Autowired
private	PaymentServiceImplementation paymentServiceiimpl;
	@Autowired
private EmailServiceImplementation emailServiceImpl;
@PostMapping("/create-order")
public PaymentResponseDTO createOrder(@RequestBody PaymentRequestDTO request) throws Exception {
    return paymentServiceiimpl.createOrder(request);
}
@PostMapping("/success")
public String paymentSuccess(@RequestBody  PaymentRequestDTO request) {
	emailServiceImpl.sendPaymentEmail(request.getEmail(),
			request.getPaymentId(),
			String.valueOf(request.getAmount()));
	return "Payment success & sent email";
}

}