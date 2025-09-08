package com.ecourier.dto;

import javax.validation.constraints.Max;
import javax.validation.constraints.Min;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;

import com.ecourier.entity.CourierStatus;

import lombok.Builder;
import lombok.Data;
 
@Data
@Builder
public class CourierDetailsDto {

    private long courierId;

    @Min(value = 1, message = "Customer Id must be a positive number")
//    @Max(value=5,message = "customer id must be 5 numbers")
    private long customerId;

    @Min(value = 1, message = "Tracking Number must be a positive number")
    private long trackingNumber;

    @NotNull(message = "Received At cannot be null")
    @Size(min = 1, message = "Received At must not be empty")
    private String recievedAt;

    @NotNull(message = "Status cannot be null")
    private CourierStatus status;
    public CourierDetailsDto() {
        super();
        // TODO Auto-generated constructor stub
    }
    public CourierDetailsDto(long courierId, long customerId, long trackingNumber, String recievedAt,
            CourierStatus status) {
        super();
        this.courierId = courierId;
        this.customerId = customerId;
        this.trackingNumber = trackingNumber;
        this.recievedAt = recievedAt;
        this.status = status;
    }
    public long getCourierId() {
        return courierId;
    }
    public void setCourierId(long courierId) {
        this.courierId = courierId;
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
    public String getRecievedAt() {
        return recievedAt;
    }
    public void setRecievedAt(String recievedAt) {
        this.recievedAt = recievedAt;
    }
    public CourierStatus getStatus() {
        return status;
    }
    public void setStatus(CourierStatus status) {
        this.status = status;
    }
    @Override
    public String toString() {
        return "CourierDetailsDto [courierId=" + courierId + ", customerId=" + customerId + ", trackingNumber="
                + trackingNumber + ", recievedAt=" + recievedAt + ", status=" + status + "]";
    }


}

