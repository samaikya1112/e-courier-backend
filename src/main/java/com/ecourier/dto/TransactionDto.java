package com.ecourier.dto;

import javax.validation.constraints.NotNull;

import com.ecourier.entity.PaymentMethod;

import lombok.Builder;
import lombok.Data;
@Data
@Builder
public class TransactionDto {
	@NotNull(message="Trasacation Id should not be null")
	private long transactionId;
	@NotNull(message="Customer Id should not be null")
	private long customerId;
	@NotNull(message="TrackingNumber Id should not be null")
	private long trackingNumber;
	@NotNull(message="Amount should not be null")
	private double amount;
	@NotNull(message="Select any one method")
	private PaymentMethod method;
	public TransactionDto(long transactionId,
			 long customerId,
		 long trackingNumber,
			 double amount,
		 PaymentMethod method) {
		super();
		this.transactionId = transactionId;
		this.customerId = customerId;
		this.trackingNumber = trackingNumber;
		this.amount = amount;
		this.method = method;
	}
	@Override
	public String toString() {
		return "TransactionDto [transactionId=" + transactionId + ", customerId=" + customerId + ", trackingNumber="
				+ trackingNumber + ", amount=" + amount + ", method=" + method + "]";
	}
	public TransactionDto() {
		super();
		// TODO Auto-generated constructor stub
	}
	public long getTransactionId() {
		return transactionId;
	}
	public void setTransactionId(long transactionId) {
		this.transactionId = transactionId;
	}
	public long getCustomerId() {
		return customerId;
	}
	public void setCustomerId(long customerId) {
		this.customerId = customerId;
	}
	public long getTrackingNumber() {
		return trackingNumber;
	}
	public void setTrackingNumber(long trackingNumber) {
		this.trackingNumber = trackingNumber;
	}
	public double getAmount() {
		return amount;
	}
	public void setAmount(double amount) {
		this.amount = amount;
	}
	public PaymentMethod getMethod() {
		return method;
	}
	public void setMethod(PaymentMethod method) {
		this.method = method;
	}
	
}
