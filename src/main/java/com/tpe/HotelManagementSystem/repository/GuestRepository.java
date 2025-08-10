package com.tpe.HotelManagementSystem.repository;

import com.tpe.HotelManagementSystem.domain.Guest;
import com.tpe.HotelManagementSystem.domain.Hotel;

import java.util.List;

public interface GuestRepository {
    void create(Guest guest);
    Guest findById(Integer id);
    void update(Guest guest);
    void delete(Integer id);
    List<Guest> findAll();
}
