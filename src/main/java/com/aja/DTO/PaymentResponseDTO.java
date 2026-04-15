package com.aja.DTO;

import lombok.Getter;
import lombok.Setter;

@Setter
@Getter

public class PaymentResponseDTO {
	
	private String orderId;
	private Double amount;
	private String currency;
	
	private String status;

}
