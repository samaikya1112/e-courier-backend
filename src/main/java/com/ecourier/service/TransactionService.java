package com.ecourier.service;
import com.ecourier.dto.TransactionDto;
import com.ecourier.entity.Transaction;
import com.ecourier.exception.InvalidInputException;
import com.ecourier.exception.TransactionIdNotFoundException;

public interface TransactionService {
    public TransactionDto payBill(TransactionDto transaction) ;
    public  TransactionDto viewBill(long transactionId) throws TransactionIdNotFoundException;
   public  String cancelPayment(long transactionId) throws TransactionIdNotFoundException;
}