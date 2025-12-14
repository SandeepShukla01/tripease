package com.example.tripease.transformer;

import com.example.tripease.Enum.Gender;
import com.example.tripease.dto.request.CustomerRequest;
import com.example.tripease.dto.response.CustomerResponse;
import com.example.tripease.models.Customer;

import java.util.List;

public class CustomerTransformer {
    public static Customer customerRequestToCustomer(CustomerRequest customerRequest){
        // requestdto to entity conversion
//        Customer customer = new Customer();
//        customer.setName(customerRequest.getName());
//        customer.setAge(customerRequest.getAge());
//        customer.setEmailId((customerRequest.getEmailId()));
//        customer.setGender(customerRequest.getGender());
        Customer customer = Customer.builder()
                .name(customerRequest.getName())
                .age(customerRequest.getAge())
                .emailId(customerRequest.getEmailId())
                .gender(customerRequest.getGender())
                .build();
        return customer;

    }
    public static CustomerResponse customerToCustomerResponse(Customer customer) {
        //saved entity to response dto
//        CustomerResponse customerResponse = new CustomerResponse();
//        customerResponse.setName(customer.getName());
//        customerResponse.setAge(customer.getAge());
//        customerResponse.setEmailId(customer.getEmailId());
//        return customerResponse;
//
        CustomerResponse customerResponse = CustomerResponse.builder()
                .name(customer.getName())
                .emailId(customer.getEmailId())
                .age(customer.getAge())
                .build();
        return customerResponse;

    }


    }
