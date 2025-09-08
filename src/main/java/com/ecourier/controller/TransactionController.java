package com.ecourier.controller;
import javax.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.ecourier.service.impl.TransactionServiceImpl;
import com.ecourier.dto.OrderDto;
import com.ecourier.dto.TransactionDto;
import com.ecourier.entity.Transaction;
import com.ecourier.exception.TransactionIdNotFoundException;

@RestController
@RequestMapping("/transaction")
public class TransactionController {
	@Autowired
	private TransactionServiceImpl transactionServiceImpl;
	@PostMapping("/addPayment") 
	public TransactionDto payBill(@Valid @RequestBody TransactionDto transaction) {
	    TransactionDto payment=transactionServiceImpl.payBill(transaction);
	    return payment;
	}
	@DeleteMapping("/cancelPayment/{id}")
	public String cancelPayment(@PathVariable ("id")long transactionid) throws TransactionIdNotFoundException {
	    String message = transactionServiceImpl.cancelPayment(transactionid);
	    return message;
	}
	@GetMapping("/transactionById/{id}")
	public TransactionDto viewBill(@PathVariable ("id")long transactionid) throws TransactionIdNotFoundException{
	TransactionDto list=transactionServiceImpl.viewBill(transactionid);
	    return list;
	}
	
}
