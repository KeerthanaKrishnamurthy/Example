package com.learninghotel.HotelLive.modal;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Getter;
import lombok.Setter;

@Entity
@Getter
@Setter
public class Hotel {
    String hotelAddress;
    private int hotelCapacity;
    private int noOfRooms;
    private String hotelPhone;
    private String hotelName;
    private String hotelRating;
    int noOfHalls;
    int noOfFloors;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long hotelId;

}
