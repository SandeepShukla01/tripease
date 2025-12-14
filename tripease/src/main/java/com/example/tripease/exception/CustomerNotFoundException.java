package com.example.tripease.exception;

public class CustomerNotFoundException extends RuntimeException{

    public CustomerNotFoundException(String message){
        super(message); // super = To parent RuntimeException ka constructor call hota hai RuntimeException message ko store karta hai jb error print hota h

    }
}
