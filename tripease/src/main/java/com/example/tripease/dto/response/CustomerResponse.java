package com.example.tripease.dto.response;

import lombok.*;
//@Getter chahiye hota ha
@NoArgsConstructor
@AllArgsConstructor // jackson object banate waqt NEVER uses AllArgsConstructor
@Getter
@Setter
@Builder // way to create object
public class CustomerResponse { //Controller ka object → Jackson usko JSON me convert karke Postman ko bhej deta hai.

    private String name;
    private int age;
    private String emailId;
}
