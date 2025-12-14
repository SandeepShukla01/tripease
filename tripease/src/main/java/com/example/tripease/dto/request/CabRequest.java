package com.example.tripease.dto.request;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@NoArgsConstructor
@AllArgsConstructor // jackson object banate waqt NEVER uses AllArgsConstructor
@Getter
@Setter

public class CabRequest {

    private String cabNumber;
    private String cabModel;
    private double perKmRate;
    private boolean available;
}
