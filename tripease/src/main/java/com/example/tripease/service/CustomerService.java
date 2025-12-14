package com.example.tripease.service;

import com.example.tripease.Enum.Gender;
import com.example.tripease.dto.request.CustomerRequest;
import com.example.tripease.dto.response.CustomerResponse;
import com.example.tripease.exception.CustomerNotFoundException;
import com.example.tripease.models.Customer;
import com.example.tripease.repository.CustomerRepository;
import com.example.tripease.transformer.CustomerTransformer;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class CustomerService {
     @Autowired
    CustomerRepository customerRepository;
    public CustomerResponse addCustomer(CustomerRequest customerRequest) {
      Customer customer =  CustomerTransformer.customerRequestToCustomer(customerRequest);// requestdto to entity conversion
       Customer savedCustomer= customerRepository.save(customer);   //save the entity to Db// .save puri row return kr deta h
        return CustomerTransformer.customerToCustomerResponse(customer); //saved entity to response dto

    }

    public CustomerResponse getCustomer(int customerId) {
     Optional<Customer> optionalCustomer  =  customerRepository.findById(customerId); // findbyId(db mei pk ke base par data dega) and optionalCustomer(optional) ya toh entity ayegi  ya empty , return type optional hai
        if(optionalCustomer.isEmpty()){
            throw new CustomerNotFoundException("Invalid customer id"); // khud apna exception define krke throw kr rhe taki error messg clean rhe

        }
        Customer savedCustomer = optionalCustomer.get();//saved entity to response dto
        return CustomerTransformer.customerToCustomerResponse(savedCustomer); //.get customer entity return kr dega
    }

    public List<CustomerResponse> getAllByGender(Gender gender) {
        List<Customer> customers = customerRepository.findByGender(gender);
        List<CustomerResponse> customerResponses = new ArrayList<>();//entity to response dto
        for(Customer customer: customers){
            customerResponses.add(CustomerTransformer.customerToCustomerResponse(customer));

        }
        return customerResponses;
    }

    public List<CustomerResponse> getAllByGenderAndAge(Gender gender, int age) {
        List<Customer> customers = customerRepository.findByGenderAndAge(gender,age);
        List<CustomerResponse> customerResponses = new ArrayList<>();//entity to response dto

        for(Customer customer: customers){
            customerResponses.add(CustomerTransformer.customerToCustomerResponse(customer));

        }
        return customerResponses;
    }

    public List<CustomerResponse> getAllByGenderAndAgeGreaterThan(String gender, int age) {
        List<Customer> customers = customerRepository.getAllByGenderAndAgeGreaterThan(gender,age);
        List<CustomerResponse> customerResponses = new ArrayList<>();//entity to response dto

        for(Customer customer: customers){
            customerResponses.add(CustomerTransformer.customerToCustomerResponse(customer));

        }
        return customerResponses;

    }
}
