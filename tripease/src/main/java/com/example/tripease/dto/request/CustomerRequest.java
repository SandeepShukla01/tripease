package com.example.tripease.dto.request;

import com.example.tripease.Enum.Gender;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
////@NoArgsConstructor + @Setter chahiye hote hain
@NoArgsConstructor // Jackson ko object banane ke liye chahiye
@AllArgsConstructor // jackson object banate waqt NEVER uses AllArgsConstructor
@Getter  //JSON ke liye nahi, sirf data read karne ke liye
@Setter  //Jackson values set karta hai

  // @Entity isliye comment kiya kyunki @entity class ko database table ke saath map karne ke liye use hota hai par yeh db se map nhi kr rhe sirf input le rhe hai
public class CustomerRequest { //Client se aaya JSON → Jackson usko Java object (DTO) me convert karta hai.
    private   String name;
    private   int age;
    private    String emailId;
   // @Enumerated(EnumType.STRING) // gender store as string db mein lekin yeh dto store nhi hoga sirf input lene ke liye use hoga isliye comment kr diya
    private Gender gender;
}
