package com.tpe.HotelManagementSystem.controller;

import com.tpe.HotelManagementSystem.domain.Hotel;
import com.tpe.HotelManagementSystem.exception.HotelNotFoundException;
import com.tpe.HotelManagementSystem.service.HotelService;

import java.util.List;

public class HotelController {

    private final HotelService hotelService = new HotelService();

    public Hotel findById(Integer id) {
        try {
            Hotel hotel = hotelService.findById(id);
            System.out.println(hotel.toString());
            return hotel;
        } catch (HotelNotFoundException e) {
            System.err.println("Hata: " + e.getMessage());
            return null; // veya istersen exception'ı tekrar fırlatabilirsin
        }
    }
    public List<Hotel> findAll() {
        try {
            List<Hotel> hotels = hotelService.findAll();
            hotels.forEach(hotel -> System.out.println(hotel.toString()));
            return hotels;
        }catch (HotelNotFoundException e) {
            System.err.println("Hata: " + e.getMessage());
            return null;
        }

    }
    public void create(Hotel hotel) {
        hotelService.create(hotel);
    }
    public void update(Hotel hotel) {
        hotelService.update(hotel);
    }
    public void delete(Integer id) {
        hotelService.delete(id);

    }

}

