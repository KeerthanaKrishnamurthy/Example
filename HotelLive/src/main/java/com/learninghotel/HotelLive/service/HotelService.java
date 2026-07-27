package com.learninghotel.HotelLive.service;

import com.learninghotel.HotelLive.modal.Hotel;
import com.learninghotel.HotelLive.repository.HotelRepository;
import org.springframework.stereotype.Service;
//Dependency injection - We don't have to download external libraries. Everything is available in Maven pom.xml
@Service
public class HotelService {
    private HotelRepository hotelRepository;
    public HotelService(HotelRepository hotelRepository) {
        this.hotelRepository = hotelRepository;
    }
    public Hotel addHotel(Hotel hotel) {
        return hotelRepository.save(hotel);
    }
}
