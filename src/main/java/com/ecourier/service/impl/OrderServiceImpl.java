package com.ecourier.service.impl;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
 
import javax.validation.Valid;
 
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ecourier.dto.OrderDto;
import com.ecourier.entity.OrderEntity;
import com.ecourier.exception.TrackingNumberNotFoundException;
import com.ecourier.repo.OrderRepository;
import com.ecourier.service.OrderService;

@Service
public class OrderServiceImpl implements OrderService {
    @Autowired
    private OrderRepository orderRepo;
 
    @Override
    public OrderDto placeOrder(@Valid OrderDto placeorderDTO) {
         try {
             // Create entity from DTO
             OrderEntity orderEntity = new OrderEntity();
            orderEntity.setTrackingNumber(placeorderDTO.getTrackingNumber());
            orderEntity.setName(placeorderDTO.getName());
            orderEntity.setAddress(placeorderDTO.getAddress());
            orderEntity.setMobileNo(placeorderDTO.getMobileNo());
            orderEntity.setFromLocation(placeorderDTO.getFromLocation());
            orderEntity.setFromPinCode(placeorderDTO.getFromPinCode());
            orderEntity.setToLocation(placeorderDTO.getToLocation());
            orderEntity.setToPinCode(placeorderDTO.getToPinCode());
            orderEntity.setAmount(placeorderDTO.getAmount());
             // Save to repository
             orderRepo.save(orderEntity);
             // Create DTO from entity
             return new OrderDto(orderEntity.getTrackingNumber(),orderEntity.getName(), orderEntity.getAddress(), orderEntity.getMobileNo(),
                                   orderEntity.getFromLocation(), orderEntity.getFromPinCode(),orderEntity.getToLocation(),orderEntity.getToPinCode(),orderEntity.getAmount());
         } catch (Exception e) {
             throw new RuntimeException("Error occurred while saving order details", e);
         }
     }

    @Override
    public OrderDto updateOrder(OrderDto updateorderDTO) {
         try {
             // Create entity from DTO
             OrderEntity orderEntity = new OrderEntity();
            orderEntity.setTrackingNumber(updateorderDTO.getTrackingNumber());
            orderEntity.setName(updateorderDTO.getName());
            orderEntity.setAddress(updateorderDTO.getAddress());
            orderEntity.setMobileNo(updateorderDTO.getMobileNo());
            orderEntity.setFromLocation(updateorderDTO.getFromLocation());
            orderEntity.setFromPinCode(updateorderDTO.getFromPinCode());
            orderEntity.setToLocation(updateorderDTO.getToLocation());
            orderEntity.setToPinCode(updateorderDTO.getToPinCode());
            orderEntity.setAmount(updateorderDTO.getAmount());
             // Save to repository
             orderRepo.save(orderEntity);
 
             // Create DTO from entity
             return new OrderDto(orderEntity.getTrackingNumber(),orderEntity.getName(), orderEntity.getAddress(), orderEntity.getMobileNo(),
                                   orderEntity.getFromLocation(), orderEntity.getFromPinCode(),orderEntity.getToLocation(),orderEntity.getToPinCode(),orderEntity.getAmount());
         } catch (Exception e) {
             throw new RuntimeException("Error occurred while updating order details", e);
         }
    }
    @Override
    public String cancelOrder(long trackingNumber) throws TrackingNumberNotFoundException {
        Optional<OrderEntity> p= orderRepo.findById(trackingNumber);
        if(p.isPresent()) {
            orderRepo.delete(p.get());
            return "Order Successfully Cancelled";
        }
        else {
            throw new TrackingNumberNotFoundException("Tracking Number Not Found");
        }
    }
    @Override
    public List<OrderDto> viewAllOrders() {
          try {
                List<OrderEntity> orderEntities = orderRepo.findAll();
                List<OrderDto> orderDTOS = new ArrayList<>();
                for (OrderEntity orderEntity : orderEntities) {
                    // Create DTO from entity
                    orderDTOS.add(new OrderDto(orderEntity.getTrackingNumber(),orderEntity.getName(), orderEntity.getAddress(), orderEntity.getMobileNo(),
                            orderEntity.getFromLocation(), orderEntity.getFromPinCode(),orderEntity.getToLocation(),orderEntity.getToPinCode(),orderEntity.getAmount()));
                }
                return orderDTOS;
            } catch (Exception e) {
                throw new RuntimeException("Error occurred while viewing all the orders", e);
            }
        }
}


