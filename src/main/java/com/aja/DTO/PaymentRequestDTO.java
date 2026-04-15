package com.aja.DTO;

import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class PaymentRequestDTO {
	
	
private Double amount;
private String paymentId;
private String email;

private Long userId;
}
