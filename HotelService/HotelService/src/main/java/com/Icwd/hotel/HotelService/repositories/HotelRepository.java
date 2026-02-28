package com.Icwd.hotel.HotelService.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.Icwd.hotel.HotelService.entities.Hotel;

public interface HotelRepository extends JpaRepository<Hotel, String> {

}
