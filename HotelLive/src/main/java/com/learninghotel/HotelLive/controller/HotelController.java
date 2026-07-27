package com.learninghotel.HotelLive.controller;

import com.learninghotel.HotelLive.modal.Hotel;
import com.learninghotel.HotelLive.service.HotelService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

//public class HotelController {
    //CreateHotel API to store data in the DB
    //FetchHotelInfo API to fetch info from the DB
    //DeleteHotel API to delete data in the DB
    //get, post, put and patch - Methods
    //REST - 1. Endpoint 2. Request Type if the HTTP method is post or patch
    //       3. Header 4. Response
    @RestController
    @RequestMapping("/hotels")
    public class HotelController {

        private final HotelService hotelService;

        public HotelController(HotelService hotelService) {
            this.hotelService = hotelService;
        }

        @PostMapping
        public ResponseEntity<Hotel> addHotel(@RequestBody Hotel hotel) {
            Hotel savedHotel = hotelService.addHotel(hotel);
            return ResponseEntity
                    .status(HttpStatus.CREATED)
                    .body(savedHotel);
        }
    }

//}
