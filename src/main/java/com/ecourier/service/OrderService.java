package com.ecourier.service;

import java.util.List;

import com.ecourier.dto.OrderDto;
import com.ecourier.entity.OrderEntity;
import com.ecourier.exception.TrackingNumberNotFoundException;
public interface OrderService {
    public OrderDto placeOrder(OrderDto placeorder)  ;
    public OrderDto updateOrder(OrderDto updateorder);
    public String cancelOrder(long id) throws TrackingNumberNotFoundException;;
    List<OrderDto> viewAllOrders();
}
