package com.example.tripease.repository;

import com.example.tripease.Enum.Gender;
import com.example.tripease.models.Customer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository

public interface CustomerRepository extends JpaRepository<Customer,Integer> { // modalname ,datatype pk ka
   List<Customer> findByGender(Gender gender);
   List<Customer>findByGenderAndAge(Gender gender, int age);
   //HQL - hibernate query language
//@Query("select c from Customer c where c.gender = :gender and c.age> :age")// :=variable use krne ke liye normal sql mein hum table and uske col ke base query likte hai par yha java obj and uske attribute ke base par likha hai
//   List<Customer>getAllByGenderAndAgeGreaterThan(@Param("gender") Gender gender,
//                                                 @Param("age") int age);
   @Query(value = "select * from customer c where gender = :gender and age> :age",nativeQuery = true)// :=variable use krne ke liye nornal sql hum table and uske col ke base query likte hai par yha java obj and uske attribute ke base par likha hai
   List<Customer>getAllByGenderAndAgeGreaterThan(@Param("gender") String gender,// db ko enum smj nhi ata usko smj ata hai enum,varchar yeh ab
                                                 @Param("age") int age);



}