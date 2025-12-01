package com.consult.marvel.customer.controller;

import com.consult.marvel.customer.dto.CanadianPhoneNumberRequest;
import com.consult.marvel.customer.dto.CustomerProfileRequest;
import com.consult.marvel.customer.service.CustomerService;
import lombok.extern.log4j.Log4j2;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/v3/customers")
@Log4j2
public class CustomerController {

    @Autowired
    private CustomerService customerService;

    @PostMapping("/validation/phone")
    public ResponseEntity<?> validatePhone(@RequestBody CanadianPhoneNumberRequest canadianPhoneNumberRequest) {
        return ResponseEntity.ok(customerService.validatePhone(canadianPhoneNumberRequest));
    }

    @GetMapping("/profile")
    public ResponseEntity<?> getProfile(@RequestHeader("X-Customer-ID") String customerId) {
        return ResponseEntity.ok(customerService.getProfile(customerId));
    }

    @PutMapping("/profile")
    public ResponseEntity<?> updateProfile(@RequestHeader("X-Customer-ID") String customerId, @RequestBody CustomerProfileRequest customerProfileRequest) {
        return ResponseEntity.ok(customerService.updateProfile(customerId, customerProfileRequest));
    }

}
