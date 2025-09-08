package com.ecourier.service.impl;
import java.util.ArrayList;
import java.util.List;

 
import javax.validation.Valid;
 
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ecourier.dto.CourierDetailsDto;
import com.ecourier.entity.CourierDetails;

import com.ecourier.entity.CourierStatus;


import com.ecourier.exception.CourierIdNotFoundException;

import com.ecourier.repo.CourierDetailsRepo;
import com.ecourier.service.CourierDetailsService;
 
@Service
public class CourierDetailsServiceImpl implements CourierDetailsService {
    @Autowired
    private CourierDetailsRepo repo1;
    @Override
    public CourierDetailsDto updateCourierStatus(long courierId,CourierStatus status) throws CourierIdNotFoundException {
        try {
                CourierDetails courierDetails =repo1.findByCourierId(courierId);
                if(courierDetails==null) {
                    throw new CourierIdNotFoundException("Courier not found with courierId:" + courierId);
                } 
                courierDetails.setStatus(status);
                repo1.save(courierDetails);
                return new CourierDetailsDto(courierDetails.getCourierId(),courierDetails.getCustomerId(),courierDetails.getTrackingNumber(),courierDetails.getRecievedAt(),courierDetails.getStatus());
           } catch (Exception e) {
            throw new RuntimeException("Error occurred while updating courier status", e);
        }
}
        @Override
        public CourierDetailsDto checkCourierDetails(long courierId) throws CourierIdNotFoundException{
            try {
                CourierDetails courierDetails = repo1.findByCourierId(courierId);
                if (courierDetails == null) {
                    throw new CourierIdNotFoundException("Courier not found with courierId: " + courierId);
                }
                return new CourierDetailsDto(courierDetails.getCourierId(),courierDetails.getCustomerId(), courierDetails.getTrackingNumber(),
                        courierDetails.getRecievedAt(), courierDetails.getStatus());
            } catch (Exception e) {
                throw new RuntimeException("Error occurred while Checking courier", e);
            }
}
        @Override
        public List<CourierDetailsDto> viewAllCourier() {

        try {
            List<CourierDetails> courierDetails = repo1.findAll();
                List<CourierDetailsDto> courierDetailsDto = new ArrayList<>();
                for (CourierDetails courierDetail : courierDetails) {
                    courierDetailsDto.add(new CourierDetailsDto(courierDetail.getCourierId(),courierDetail.getCustomerId(), courierDetail.getTrackingNumber(),
                            courierDetail.getRecievedAt(), courierDetail.getStatus()));
                }
                return courierDetailsDto;
            } catch (Exception e) {
                throw new RuntimeException("Error occurred while viewing couriers", e);
            }
        }

        @Override
        public CourierDetailsDto addCourierDetails(@Valid CourierDetailsDto courierdetails1) {
            try {
                CourierDetails courierDetails = new CourierDetails();
                courierDetails.setCourierId(courierdetails1.getCustomerId());
                courierDetails.setCustomerId(courierdetails1.getCustomerId());
                courierDetails.setTrackingNumber(courierdetails1.getTrackingNumber());
                courierDetails.setRecievedAt(courierdetails1.getRecievedAt());
                courierDetails.setStatus(courierdetails1.getStatus());
                repo1.save(courierDetails);
                return new CourierDetailsDto(courierDetails.getCourierId(),courierDetails.getCustomerId(), courierDetails.getTrackingNumber(),
                        courierDetails.getRecievedAt(), courierDetails.getStatus());
            } catch (Exception e) {
                throw new RuntimeException("Error occurred while adding courier details", e);
            }  
        }
}


