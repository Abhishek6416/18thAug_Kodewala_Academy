package com.kodewala.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;



import com.kodewala.pojo.InvoiceRequest;

@RestController
@RequestMapping("/invoice")
public class InvoiceController {
	


	
	@PostMapping("/generateInvoice")
	public String generateInvoice(@RequestBody InvoiceRequest invoiceRequest) {
		
		double amount=invoiceRequest.getPrice()*invoiceRequest.getQty();
		
		  // generate random number
	    int random = (int)(Math.random() * 900) + 100; // 3 digit number

	    // generate invoice id
	    String id = "INV-"
	            + invoiceRequest.getCustomerId() + "-"
	            + invoiceRequest.getItem().substring(0, 3).toUpperCase() + "-"
	            + System.currentTimeMillis() + "-"
	            + random;

	    return "Invoice Generated | ID: " + id + " | Amount: " + amount;
	}

}
