package com.example.tripease.models;
import java.util.List;
import java.util.ArrayList;

import com.example.tripease.Enum.Gender;

import jakarta.persistence.*;
import lombok.*;



@NoArgsConstructor
@AllArgsConstructor // jackson object banate waqt NEVER uses AllArgsConstructor


@Getter
@Setter
@ToString

//@JsonIgnoreProperties({"hibernateLazyInitializer", "handler"})  future koi problem solve krne ke liye
@Entity
 @Builder // way to make an object manually
public class Customer {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)


      private int customerId;
   private   String name;
   private   int age;
   @Column(unique = true,nullable = false)
  private    String emailId;
    @Enumerated(EnumType.STRING) // gender store as string ,enum = predefined and fix
     private Gender gender;
   // @JsonIgnore
     @OneToMany(cascade =  CascadeType.ALL)// customer to Booking and all crud/jpa operation cascade  in there parent is customer and child is booking
             @JoinColumn(name = "customer_id") //fk ka column banata hai and the fk always stored in many side table like in booking
    List<Booking> bookings = new ArrayList<>(); // customer to booking relationship one to many
//  Booking booking; //jb 1 chiye ho lekin and List banaayi kyunki ek Customer ki bohot saari Booking ho sakti hai.
}
