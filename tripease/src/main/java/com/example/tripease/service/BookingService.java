package com.example.tripease.service;

import com.example.tripease.dto.request.BookingRequest;
import com.example.tripease.dto.response.BookingResponse;
import com.example.tripease.exception.CabUnavailableException;
import com.example.tripease.exception.CustomerNotFoundException;
import com.example.tripease.models.Booking;
import com.example.tripease.models.Cab;
import com.example.tripease.models.Customer;
import com.example.tripease.models.Driver;
import com.example.tripease.repository.BookingRepository;
import com.example.tripease.repository.CabRepository;
import com.example.tripease.repository.CustomerRepository;
import com.example.tripease.repository.DriverRepository;
import com.example.tripease.transformer.BookingTransformer;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class BookingService {

    @Autowired
    CustomerRepository customerRepository;

    @Autowired
    DriverRepository driverRepository;

    @Autowired
    BookingRepository bookingRepository;

    @Autowired
    CabRepository cabRepository; // bean object

    @Autowired
    JavaMailSender javaMailSender;

    public BookingResponse bookCab(BookingRequest bookingRequest, int customerId) {

        // check ki customer exist karta hai ya nahi
        Optional<Customer> optionalCustomer = customerRepository.findById(customerId);
        if (optionalCustomer.isEmpty()) {
            throw new CustomerNotFoundException("Invalid customer Id");
        }

        Customer customer = optionalCustomer.get(); // customer extract kar liya

        // available cab select karne ke liye query
        Cab availableCab = cabRepository.getAvailableCabRandomly();
        if (availableCab == null) {
            throw new CabUnavailableException("Sorry! No cabs available");
        }

        // requestdto → entity convert + bill calculate
        Booking booking = BookingTransformer.bookingRequestToBooking(
                bookingRequest,
                availableCab.getPerKmRate()
        );

        // booking ko db me save kiya (yeh bookingId generate karega)
        Booking savedBooking = bookingRepository.save(booking);

        // cab ko unavailable kar diya
        availableCab.setAvailable(false);

        // savedBooking ko customer ki list me add kar diya
        customer.getBookings().add(savedBooking);

        // cab ke through driver nikal liya
        Driver driver = driverRepository.getDriverByCabId(availableCab.getCabId());
        if (driver == null) {
            throw new RuntimeException("Driver not found for this cab");
        }

        // savedBooking ko driver ki list me add kar diya
        driver.getBooking().add(savedBooking);

        // customer save → booking table me customer_id set ho jayega
        Customer savedCustomer = customerRepository.save(customer);

        // driver save → booking table me driver_id set ho jayega
        Driver savedDriver = driverRepository.save(driver);

        // ✅ MAIL FAILURE SE BOOKING FAIL NA HO
        try {
            sendEmail(savedCustomer);
        } catch (Exception e) {
            System.out.println("Mail failed but booking successful");
        }

        // final response dto returna
        return BookingTransformer.bookingToBookingResponse(
                savedBooking,
                savedCustomer,
                availableCab,
                savedDriver
        );
    }

    private void sendEmail(Customer customer) {
        String text = "congress! " + customer.getName() + ". your cab has been booked";
        SimpleMailMessage simpleMailMessage = new SimpleMailMessage(); // yeh inbuilt class hai
        simpleMailMessage.setFrom("sandeep.shuklacome1@gmail.com");
        simpleMailMessage.setTo(customer.getEmailId());
        simpleMailMessage.setSubject("Cab Booked!");
        simpleMailMessage.setText(text);
        javaMailSender.send(simpleMailMessage);
    }
}
