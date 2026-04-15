package com.aja.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.aja.DTO.MailRequest;
import com.aja.service.impl.EmailServiceImplementation;
@RestController
@RequestMapping("/api/email")
public class EmailController {
	@Autowired
private	EmailServiceImplementation emailServiceImpl;
	@PostMapping("/send")
	public  String sendEmail(@RequestBody MailRequest request) {
		System.out.println("controller hit");
	
		emailServiceImpl.sendPaymentEmail(
			request.getTo(),
			request.getSubject(),
			request.getBody());
	return "Email sent successfully";
}
	@GetMapping("/test-mail")
	public String test() {
	    emailServiceImpl.sendPaymentEmail(
	        "your_test@gmail.com",
	        "Test",
	        "Mail working!"
	    );
	    return "sent";
	}
}

