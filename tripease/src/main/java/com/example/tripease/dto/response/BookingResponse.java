package com.example.tripease.dto.response;

import com.example.tripease.Enum.TripStatus;
import lombok.*;

import java.util.Date;

@NoArgsConstructor
@AllArgsConstructor // jackson object banate waqt NEVER uses AllArgsConstructor
@Getter
@Setter
@Builder //BookingTransformer builder use karta hai taaki sari fields ek clean way me set kar sake.and way to create object
public class BookingResponse {
    String pickup;
    String destination;
    double tripDistanceInkm;
    TripStatus tripStatus;
    double billAmount;
    Date bookedAt;
    Date lastUpdateAt;
    CustomerResponse customer;
    CabResponse cabResponse;
    CabResponse cab;


}
