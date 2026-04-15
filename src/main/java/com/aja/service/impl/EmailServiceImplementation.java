package com.aja.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

import com.aja.service.EmailService;
@Service
public class EmailServiceImplementation implements EmailService {

	@Autowired
private	JavaMailSender mailSender;
	
	@Override
	public void sendPaymentEmail(String to, String paymentId, String amount) {
		// TODO Auto-generated method stub
		 String subject = "Payment Successful ✅";
		 String body="Hello,\n\n"
				 +"Your payment was successful.\n\n"
				 +"Payment ID :"+paymentId+"\n"
				 +"Amount : ₹"+amount+"\n\n"
				 +"Thank you for your payment";
		
		SimpleMailMessage msg=new SimpleMailMessage();
		msg.setTo(to);
		msg.setSubject(subject);
		msg.setText(body);
		msg.setFrom("nampallyradhika07@gmail.com");
		
		mailSender.send(msg);
		
	}

}
