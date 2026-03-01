package com.bank.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.bank.service.AccountService;

@RestController
@RequestMapping("/account")
public class AccountController {
	
	@Autowired
	AccountService accountService;
	
	@PostMapping("/transfer")
	public ResponseEntity<String> transferMoney(@RequestParam int fromId,
	                                            @RequestParam int toId,
	                                            @RequestParam double amount) {
	    accountService.doTransaction(fromId, toId, amount);
	    return ResponseEntity.ok("Success, transaction completed");
	}


}
