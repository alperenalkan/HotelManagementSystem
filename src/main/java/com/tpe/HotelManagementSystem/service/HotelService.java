package com.tpe.HotelManagementSystem.service;

import com.tpe.HotelManagementSystem.domain.Hotel;
import com.tpe.HotelManagementSystem.exception.HotelNotFoundException;
import com.tpe.HotelManagementSystem.repository.HotelRepository;
import com.tpe.HotelManagementSystem.repository.hibernate.HotelRepositoryHibernateImpl;

import java.util.List;

/*void create(Hotel hotel);
Hotel findById(Integer id);
void update(Hotel hotel);
void delete(Integer id);
List<Hotel> findAll();*/

public class HotelService {

    private final HotelRepository hotelRepository = new HotelRepositoryHibernateImpl();

    public Hotel findById(Integer id) {
        Hotel hotel = hotelRepository.findById(id);
        if (hotel == null) {
            throw new HotelNotFoundException("Hotel not found with id: " + id);
        }
        System.out.println("Hotel found");
        return hotel;
    }
    public List<Hotel> findAll() {
        List<Hotel> hotels = hotelRepository.findAll();
        if (hotels.isEmpty()) {
            throw new HotelNotFoundException("Hotel not found");
        }
        System.out.println("Hotels found");
        return hotels;
    }
    public void create(Hotel hotel) {
        hotelRepository.create(hotel);
        System.out.println("Hotel created successfully");
    }
    public void update(Hotel hotel) {
        hotelRepository.update(hotel);
        System.out.println("Hotel updated successfully");
    }
    public void delete(Integer id) {
        hotelRepository.delete(id);
        System.out.println("Hotel deleted successfully");
    }

}

