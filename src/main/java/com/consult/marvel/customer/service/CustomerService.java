package com.consult.marvel.customer.service;

import com.consult.marvel.customer.dto.CanadianPhoneNumberRequest;
import com.consult.marvel.customer.dto.CanadianPhoneNumberResponse;
import com.consult.marvel.customer.dto.CustomerProfileRequest;
import com.consult.marvel.customer.dto.CustomerProfileResponse;
import org.springframework.stereotype.Service;

@Service
public class CustomerService {

    public CanadianPhoneNumberResponse validatePhone(CanadianPhoneNumberRequest phoneNumberDTO) {
        CanadianPhoneNumberResponse response = new CanadianPhoneNumberResponse();
        response.setValid(phoneNumberDTO != null && phoneNumberDTO.getPhoneNumber().startsWith("416")); //dummy validation
        return response;
    }

    public CustomerProfileResponse getProfile(String customerId) {

        if (customerId == null || customerId.isBlank()) {
            throw new IllegalArgumentException("Customer ID cannot be null");
        }

        CustomerProfileResponse response = new CustomerProfileResponse();
        return response;
    }

    public CustomerProfileResponse updateProfile(String customerId, CustomerProfileRequest customerProfileRequest) {

        if (customerId == null || customerId.isBlank()) {
            throw new IllegalArgumentException("Customer ID cannot be null");
        }

        CustomerProfileResponse response = new CustomerProfileResponse();
        return response;
    }
}
