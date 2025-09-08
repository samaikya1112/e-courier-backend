package com.ecourier.service.impl;



import java.util.ArrayList;
import java.util.List;

import javax.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ecourier.dto.TrackingDto;
import com.ecourier.entity.CourierStatus;
import com.ecourier.entity.Tracking;
import com.ecourier.exception.CourierNotFoundException;
import com.ecourier.exception.TrackingNotFoundException;
import com.ecourier.repo.TrackingRepo;
import com.ecourier.service.TrackingService;



@Service
public class TrackingServiceImpl implements TrackingService{
	    @Autowired
	    private TrackingRepo trackingRepository;
	        @Override
	        public TrackingDto addCourierDetails(@Valid TrackingDto courierDTO) {
	            try {
	                Tracking courierEntity = new Tracking();
	                courierEntity.setCustomerId(courierDTO.getCustomerId());
	                courierEntity.setTrackingId(courierDTO.getTrackingId());
	                courierEntity.setReceivedAt(courierDTO.getReceivedAt());
	                courierEntity.setTrackingNumber(courierDTO.getTrackingNumber());
	                courierEntity.setStatus(courierDTO.getStatus());
	                trackingRepository.save(courierEntity);
	                return new TrackingDto(courierEntity.getCustomerId(), courierEntity.getTrackingId(),courierEntity.getTrackingNumber(),
	                                      courierEntity.getReceivedAt(), courierEntity.getStatus());
	            } catch (Exception e) {
	                throw new RuntimeException("Error occurred while saving courier details", e);
	            }
	        }

	        @Override
	        public TrackingDto updateCourierStatus(long trackingNumber, CourierStatus status) {
	            try {
	                Tracking courierEntity = trackingRepository.findByTrackingNumber(trackingNumber);
	                if (courierEntity == null) {
	                    throw new CourierNotFoundException("Courier not found with trackingNumber: " + trackingNumber);
	                }
	                courierEntity.setStatus(status);
	                trackingRepository.save(courierEntity);
	                return new TrackingDto(courierEntity.getCustomerId(), courierEntity.getTrackingId(),courierEntity.getTrackingNumber(),
	                                      courierEntity.getReceivedAt(), courierEntity.getStatus());
	            } catch (Exception e) {
	                throw new RuntimeException("Error occurred while updating courier status", e);
	            }
	        }
	        @Override
	        public TrackingDto trackCourier(long trackingNumber) throws TrackingNotFoundException {
	        try {
	            Tracking courierEntity = trackingRepository.findByTrackingNumber(trackingNumber);
	            if (courierEntity == null) {
	                throw new TrackingNotFoundException("Tracking not found with trackingNumber: " + trackingNumber);
	            }
	            return new TrackingDto(courierEntity.getCustomerId(), courierEntity.getTrackingId(),courierEntity.getTrackingNumber(),
	                                  courierEntity.getReceivedAt(), courierEntity.getStatus());
	        } catch (Exception e) {
	            throw new RuntimeException("Error occurred while tracking courier", e);
	        }
	    }

	    @Override
	    public List<TrackingDto> viewCourierByStatus(CourierStatus status) {
	        try {
	            List<Tracking> courierEntities = trackingRepository.findByStatus(status);
	            List<TrackingDto> courierDTOs = new ArrayList<>();
	            for (Tracking courierEntity : courierEntities) {
	                courierDTOs.add(new TrackingDto(courierEntity.getCustomerId(), courierEntity.getTrackingId(),courierEntity.getTrackingNumber(),
	                                              courierEntity.getReceivedAt(), courierEntity.getStatus()));
	            }
	            return courierDTOs;
	        } catch (Exception e) {
	            throw new RuntimeException("Error occurred while viewing couriers by status", e);
	        }
	    }


}    
	