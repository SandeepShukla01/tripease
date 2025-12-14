package com.example.tripease.dto.request;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
//@NoArgsConstructor + @Setter chahiye hote hain
@NoArgsConstructor
@AllArgsConstructor // jackson object banate waqt NEVER uses AllArgsConstructor
@Getter
@Setter
public class BookingRequest {
    private String pickup;
    private String destination;
   private double tripDistanceInKm;
}
