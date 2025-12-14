package com.example.tripease.dto.response;

import lombok.*;

@NoArgsConstructor
@AllArgsConstructor // jackson object banate waqt NEVER uses AllArgsConstructor
@Getter
@Setter
@Builder
public class DriverResponse {
    private int driverId;
    private String name;
    private int age;
    private String emailId;
}
