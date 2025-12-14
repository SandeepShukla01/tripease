package com.example.tripease.models;

import jakarta.persistence.*;
import lombok.*;

@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
@Entity
@Table(name = "cab")
 @Builder
public class Cab {
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Id
    private int cabId;

    private String cabNumber;
    private String cabModel;
    private double perKmRate;
    private boolean available;
}
