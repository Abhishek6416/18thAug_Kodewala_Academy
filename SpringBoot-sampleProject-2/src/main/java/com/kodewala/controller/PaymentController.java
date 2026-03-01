package com.kodewala.controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.kodewala.SpringBootSampleProject2Application;
import com.kodewala.pojo.PaymentRequest;

@RestController
@RequestMapping("/zepto")
public class PaymentController {

    private final SpringBootSampleProject2Application springBootSampleProject2Application;

    PaymentController(SpringBootSampleProject2Application springBootSampleProject2Application) {
        this.springBootSampleProject2Application = springBootSampleProject2Application;
    }
	
	@PostMapping("/processPayment")
	public String generatePayment(@RequestBody PaymentRequest paymentRequest) {
		
		
		double finalAmount=paymentRequest.getAmount();
		
		String paymentMethod=paymentRequest.getPaymentType();
		
		String bank=paymentRequest.getBank();
		
		String description=paymentRequest.getDescription();
		
		System.out.println(finalAmount+" "+paymentMethod+" "+bank+" "+description);
		
		return "Pyament done SUCCESSFULLY";
	}

}
