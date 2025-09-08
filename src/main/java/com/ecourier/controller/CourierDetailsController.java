package com.ecourier.controller;
import java.util.List;

import javax.validation.Valid;
 
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ecourier.dto.CourierDetailsDto;

import com.ecourier.entity.CourierStatusDto;
import com.ecourier.exception.CourierIdNotFoundException;

import com.ecourier.service.CourierDetailsService;

@RestController
@RequestMapping("/courierdetails")
public class CourierDetailsController {
@Autowired
private CourierDetailsService service;
@PutMapping("/update/{courierId}")
public CourierDetailsDto updateCourierStatus( @PathVariable ("courierId") long courierId  ,@RequestBody CourierStatusDto status) throws CourierIdNotFoundException  {
    return this.service.updateCourierStatus(courierId, status.getStatus()); 
}
@GetMapping("/check/{courierId}")
public CourierDetailsDto checkCourierDetails(@PathVariable ("courierId") long courierId) throws CourierIdNotFoundException {
    //System.out.println(courierId);
    CourierDetailsDto check = this.service.checkCourierDetails(courierId);
    return check;
}
@PostMapping("/add")
public CourierDetailsDto addCourierDetails(@Valid @RequestBody CourierDetailsDto courierdetails ) {
    CourierDetailsDto addCourierDetails = this.service.addCourierDetails(courierdetails);
    return addCourierDetails;
}
@GetMapping("/view")
public List<CourierDetailsDto> viewAllCourier(){
    List<CourierDetailsDto> viewAllCourier = this.service.viewAllCourier();
    return viewAllCourier;
}
}


//import java.util.List;
//
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.web.bind.annotation.CrossOrigin;
//import org.springframework.web.bind.annotation.GetMapping;
//import org.springframework.web.bind.annotation.PathVariable;
//import org.springframework.web.bind.annotation.PostMapping;
//import org.springframework.web.bind.annotation.PutMapping;
//import org.springframework.web.bind.annotation.RequestBody;
//import org.springframework.web.bind.annotation.RequestMapping;
//import org.springframework.web.bind.annotation.RestController;
//import com.ecourier.entity.CourierDetails;
//import com.ecourier.entity.CourierStatus;
//import com.ecourier.entity.CourierStatusDto;
//import com.ecourier.exception.CourierNotFoundException;
//import com.ecourier.service.CourierDetailsService;
//@CrossOrigin(origins="http://localhost:3000")
//@RestController
//@RequestMapping("/courierdetails")
//public class CourierDetailsController {
//@Autowired
//private CourierDetailsService service;
//@PutMapping("/update/{courierId}")
//public CourierDetails updateCourierStatus( @PathVariable ("courierId") long courierId  , CourierStatusDto status) {
//    return this.service.updateCourierStatus(courierId, status.getStatus()); 
//}
//@GetMapping("/check/{courierid}")
//public CourierDetails checkCourierDetails(@PathVariable("courierid")long courierId) throws CourierNotFoundException {
//    CourierDetails check = this.service.checkCourierDetails(courierId);
//    return check;
//}
//@PostMapping("/add")
//public CourierDetails addCourierDetails(@RequestBody CourierDetails courierdetails ) {
//    CourierDetails addCourierDetails = this.service.addCourierDetails(courierdetails);
//    return addCourierDetails;
//}
//@GetMapping("/view")
//public List<CourierDetails> viewAllCourier(){
//    List<CourierDetails> viewAllCourier = this.service.viewAllCourier();
//    return viewAllCourier;
//}
//}
