package com.ecourier.dto;

import javax.validation.constraints.Min;

import javax.validation.constraints.NotNull;
import javax.validation.constraints.Pattern;
import javax.validation.constraints.Size;

public class OrderDto {
 
    private Long trackingNumber;

     @NotNull(message = "Invalid Name: Name is NULL")
     @Size(min = 3, max = 30, message = "Invalid Name: Must be of 3 - 30 characters")
    private String name;

     @NotNull(message = "Invalid Address: Address is NULL")
     @Size(min = 3, max = 30, message = "Invalid Address: Must be of 3 - 50 characters")
    private String address;

     @NotNull(message = "Invalid Phone number: Number is NULL")
     @Pattern(regexp = "^\\d{10}$", message = "Invalid phone number")
    private String mobileNo;

     @NotNull(message = "Invalid Location: Location is NULL")
     @Size(min = 3, max = 30, message = "Invalid Location: Must be of 3 - 30 characters")    
    private String fromLocation;

     @NotNull(message = "Invalid Location: PinCode is NULL")
    private long fromPinCode;

     @NotNull(message = "Invalid Location: Location is NULL")
     @Size(min = 3, max = 30, message = "Invalid Location: Must be of 3 - 30 characters")        
    private String toLocation;

     @NotNull(message = "Invalid Location: PinCode is NULL")
    private long toPinCode;

     @NotNull(message = "Invalid Amount: Amount is NULL")
     @Min(value = 1, message = "Invalid Amount: Equals to zero or Less than zero")
    private double amount;
 
        public OrderDto(Long trackingNumber,String name,String address,String mobileNo,String fromLocation,long fromPinCode,String toLocation,long toPinCode,double amount) {
            super();
            this.trackingNumber = trackingNumber;
            this.name = name;
            this.address = address;
            this.mobileNo = mobileNo;
            this.fromLocation = fromLocation;
            this.fromPinCode = fromPinCode;
            this.toLocation = toLocation;
            this.toPinCode = toPinCode;
            this.amount = amount;
        }
 
    public Long getTrackingNumber() {
        return trackingNumber;
    }
    public void setTrackingNumber(Long trackingNumber) {
        this.trackingNumber = trackingNumber;
    }
    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public String getAddress() {
        return address;
    }
    public void setAddress(String address) {
        this.address = address;
    }
    public String getMobileNo() {
        return mobileNo;
    }
    public void setMobileNo(String mobileNo) {
        this.mobileNo = mobileNo;
    }
    public String getFromLocation() {
        return fromLocation;
    }
 

    public void setFromLocation(String fromLocation) {
        this.fromLocation = fromLocation;
    }
 

    public long getFromPinCode() {
        return fromPinCode;
    }
 

    public void setFromPinCode(long fromPinCode) {
        this.fromPinCode = fromPinCode;
    }
 

    public String getToLocation() {
        return toLocation;
    }
 

    public void setToLocation(String toLocation) {
        this.toLocation = toLocation;
    }
 

    public long getToPinCode() {
        return toPinCode;
    }
 

    public void setToPinCode(long toPinCode) {
        this.toPinCode = toPinCode;
    }
 

    public double getAmount() {
        return amount;
    }
 

    public void setAmount(double amount) {
        this.amount = amount;
    }
 

    public OrderDto() {
        super();

    }
 

 
    
}

