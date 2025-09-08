package com.ecourier.service;

import java.util.List;

import com.ecourier.dto.CourierDetailsDto;

import com.ecourier.entity.CourierStatus;
import com.ecourier.exception.CourierIdNotFoundException;

public interface CourierDetailsService {
public CourierDetailsDto updateCourierStatus(long courierId, CourierStatus status)throws CourierIdNotFoundException;
public CourierDetailsDto checkCourierDetails(long courierId) throws CourierIdNotFoundException;
public List<CourierDetailsDto> viewAllCourier();
public CourierDetailsDto addCourierDetails(CourierDetailsDto courierdetails1);

}