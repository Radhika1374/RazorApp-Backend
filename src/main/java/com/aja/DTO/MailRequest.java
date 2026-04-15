package com.aja.DTO;

import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
public class MailRequest {

	private String to;
	private String subject;
	private String body;
}
