package com.ecourier.controller;

import java.util.List;

import javax.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ecourier.dto.OrderDto;
import com.ecourier.exception.TrackingNumberNotFoundException;
import com.ecourier.service.OrderService;

@RestController
@RequestMapping("/order")
public class OrderController {
    @Autowired
    private OrderService orderservice;
     @PostMapping("/placeorder")
     public OrderDto placeOrder( @Valid @RequestBody OrderDto placeorder){
         OrderDto place =this.orderservice.placeOrder(placeorder);
           return place;           
     }  
     @PutMapping("/update")
     public OrderDto updateOrder(@RequestBody OrderDto updateorder) {     
         OrderDto update =this.orderservice.updateOrder(updateorder);
           return update;
     }     
     @DeleteMapping("/cancel/{trackingNumber}") 
     public String cancelOrder(@PathVariable ("trackingNumber") long trackingNumber) throws TrackingNumberNotFoundException{         
         String cancel = this.orderservice.cancelOrder(trackingNumber);
         return cancel;
   }          
     @GetMapping("/viewallorders")
     public List<OrderDto> viewAllOrders(){
         List<OrderDto> allorders =this.orderservice.viewAllOrders();
           return allorders;
     }
 }

