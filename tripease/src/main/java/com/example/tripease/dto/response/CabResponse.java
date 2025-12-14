package com.example.tripease.dto.response;


import jakarta.persistence.Entity;
import lombok.*;

@NoArgsConstructor
@AllArgsConstructor // jackson object banate waqt NEVER uses AllArgsConstructor
@Getter
@Setter
@Builder //BookingTransformer builder use karta hai taaki sari fields ek clean way me set kar sake.and its a way to create object
public class CabResponse {

    private String cabNumber;
    private String cabModel;
    private double perKmRate;
    private boolean available;
    private DriverResponse driver; // yeh Driver ki sari response de dega
}
