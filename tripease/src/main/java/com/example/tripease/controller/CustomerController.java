package com.example.tripease.controller;

import com.example.tripease.Enum.Gender;
import com.example.tripease.dto.request.CustomerRequest;
import com.example.tripease.dto.response.CustomerResponse;
import com.example.tripease.service.CustomerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController // @Controller + @ResponseBody and “@RestController Spring ko batata hai ki is class ka object create karo aur iske endpoints se JSON return karo, jabki @Controller sirf object create karke HTML pages(not json) return karta hai.
@RequestMapping("/customer") //@RequestMapping batata hai URL ka kaunsa part COMMON rahega Baaki ka specific path @GetMapping, @PostMapping me likhte hain.”

public class CustomerController {
    @Autowired
    CustomerService customerService;
    @PostMapping("/add") // save like localhost:8080/customer/add
    public CustomerResponse addCustomer(@RequestBody CustomerRequest customerRequest){ // take input as a whole object / ke baad wli value
        return customerService.addCustomer(customerRequest);
    }
    @GetMapping("/get/customer-id/{id}") // customer id pass kiya aur variable id like localhost:8080/customer//get/customer-id/2
    public CustomerResponse  getCustomer(@PathVariable("id") int customerId){ // take input as a  pathvairable

        return customerService.getCustomer(customerId);
    }
    @GetMapping("/get/gender/{gender}")
    public List<CustomerResponse> getAllByGender(@PathVariable("gender") Gender gender){
        return customerService.getAllByGender(gender);
    }
 //get all the people of a particular gender and age ex - all male ages of 21
    @GetMapping("/get")
    public List<CustomerResponse> getAllBYGenderAndAge(@RequestParam Gender gender,
                                                       @RequestParam int age){
        return customerService.getAllByGenderAndAge(gender,age);
    }
    // get all th people of a particular gender and whose age>input age
    @GetMapping("/get-by-age-greater-than")
    public List<CustomerResponse> getAllBYGenderAndAgeGreaterThan(@RequestParam String gender,
                                                       @RequestParam int age){
        return customerService.getAllByGenderAndAgeGreaterThan(gender,age);
    }


}
