package com.learninghotel.HotelLive.repository;

import com.learninghotel.HotelLive.modal.Hotel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
@Repository
public interface HotelRepository extends JpaRepository<Hotel,Long> {

}
