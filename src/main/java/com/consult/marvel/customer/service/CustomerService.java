package com.consult.marvel.customer.service;

import com.consult.marvel.customer.dto.CanadianPhoneNumberRequest;
import com.consult.marvel.customer.dto.CanadianPhoneNumberResponse;
import org.springframework.stereotype.Service;

@Service
public class CustomerService {

    public CanadianPhoneNumberResponse validatePhone(CanadianPhoneNumberRequest phoneNumberDTO) {
        CanadianPhoneNumberResponse response = new CanadianPhoneNumberResponse();
        response.setValid(phoneNumberDTO != null && phoneNumberDTO.getPhoneNumber().startsWith("416")); //dummy validation
        return response;
    }

}
