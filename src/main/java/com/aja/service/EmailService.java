package com.aja.service;

public interface EmailService {
	
//	void sendEmail(String to, String subject,String body);

	void sendPaymentEmail(String to, String paymentId, String amount);

}
