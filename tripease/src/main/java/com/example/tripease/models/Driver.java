package com.example.tripease.models;

import jakarta.persistence.*;
import lombok.*;

import java.util.ArrayList;
import java.util.List;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Entity
@Table(name = "driver")
@Builder
public class Driver {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)


    private int driverId;

    @Column(name ="name")
    private   String name;
    private   int age;
    @Column(unique = true,nullable = false)
    private    String emailId;
   // private String address;
    @OneToMany(cascade = CascadeType.ALL) // driver to booking and all crud/jpa operation cascade  in there parent is Driver and child is booking
            @JoinColumn(name = "driver_id") //fk bnaega booking mein aur fk ki banegi driver ke primary key se
    List<Booking> booking = new ArrayList<>();
    @OneToOne(cascade =  CascadeType.ALL)// driver to cab // jis side par @JoinColumn likhenge whi fk banega
            @JoinColumn(name = "cab_id") // Cab_cab_id Cab Variable name in Driver and cab_id  = pk in cab table
    Cab cab;
}
