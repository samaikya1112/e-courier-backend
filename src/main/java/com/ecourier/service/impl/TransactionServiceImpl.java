package com.ecourier.service.impl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.ecourier.service.TransactionService;
import com.ecourier.dto.OrderDto;
import com.ecourier.dto.TrackingDto;
import com.ecourier.dto.TransactionDto;
import com.ecourier.entity.OrderEntity;
import com.ecourier.entity.Tracking;
import com.ecourier.entity.Transaction;
import com.ecourier.exception.InvalidInputException;
import com.ecourier.exception.TrackingNotFoundException;
import com.ecourier.exception.TransactionIdNotFoundException;
import com.ecourier.repo.TransactionRepository;
@Service
public class TransactionServiceImpl implements TransactionService{
    @Autowired
    private TransactionRepository paymentRepository;
    public TransactionServiceImpl(TransactionRepository paymentRepository ) {
        this.paymentRepository=paymentRepository;
    }
    @Override
    public TransactionDto payBill(TransactionDto transactionDto)  {
    	try {
            Transaction payment =new Transaction();
            payment.setTransactionId(transactionDto.getTransactionId());
            payment.setAmount(transactionDto.getAmount());
            payment.setCustomerId(transactionDto.getCustomerId());
            payment.setTrackingNumber(transactionDto.getTrackingNumber());
            payment.setMethod(transactionDto.getMethod());
            paymentRepository.save(payment);
            
            return new TransactionDto(payment.getTransactionId(), payment.getCustomerId(), payment.getTrackingNumber(), payment.getAmount(), payment.getMethod());
        }catch(Exception e) {
        	throw new RuntimeException("Error while doing transaction",e);
        }

    }
    @Override
    public String cancelPayment(long transactionId)throws TransactionIdNotFoundException {
        Transaction transaction = this.paymentRepository.findById(transactionId).orElse(null);
        if(transaction == null) {
        	throw new TransactionIdNotFoundException("Transaction Id not found: "+transactionId);
        }
        paymentRepository.delete(transaction);
        return "cancelled";
    }
    @Override
    public TransactionDto viewBill(long transactionId) throws TransactionIdNotFoundException{
    	try {
        Transaction transaction = this.paymentRepository.findById(transactionId).orElse(null);
        if(transaction == null) {
        	throw new TransactionIdNotFoundException("Transaction Id not found: "+transactionId);
        }
       
    return new TransactionDto(transaction.getTransactionId(), transaction.getCustomerId(),
    		transaction.getTrackingNumber(), transaction.getAmount(), transaction.getMethod());
    	}catch(Exception e) {
    		throw new RuntimeException("Error while viewing the bill",e);
    	}
    }
}