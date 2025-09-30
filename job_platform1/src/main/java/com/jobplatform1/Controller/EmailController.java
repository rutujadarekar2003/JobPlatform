package com.jobplatform1.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.jobplatform1.DTO.EmailRequest;
import com.jobplatform1.Service.EmailService;

@RestController
@RequestMapping("/api/notifications")
public class EmailController {

	@Autowired
	private EmailService emailService;
	
	
	@PostMapping("/email")
	public ResponseEntity<String>sendEmail(@RequestBody EmailRequest request){
		return ResponseEntity.ok(emailService.sendEmail(request));
	}

}
