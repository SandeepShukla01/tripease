package com.example.tripease.models;

import com.example.tripease.Enum.TripStatus;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;
import java.util.Date;


@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Entity
@Builder
public class Booking {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int bookingId;

    private String pickup;
    private String destination;

    private double tripDistanceInKm;

    @Enumerated(EnumType.STRING)
    private TripStatus tripStatus;

    private double billAmount;

    @CreationTimestamp //Kab booking create hui
    Date bookedAt;

    @UpdateTimestamp //Jab-jab booking me kuch change hoga, time automatically update hota rahega
    Date lastUpdateAt;
}
