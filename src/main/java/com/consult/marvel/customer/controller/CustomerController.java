package com.consult.marvel.customer.controller;

import com.consult.marvel.customer.dto.CanadianPhoneNumberRequest;
import com.consult.marvel.customer.service.CustomerService;
import lombok.extern.log4j.Log4j2;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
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

        try {
            return ResponseEntity.ok(customerService.validatePhone(canadianPhoneNumberRequest));
        } catch (Exception e) {
            log.error("Error validating phone number: {}", e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("Internal Server Error");
        }
    }

}
