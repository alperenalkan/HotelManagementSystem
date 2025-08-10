package com.tpe.HotelManagementSystem.controller;

import com.tpe.HotelManagementSystem.domain.Guest;
import com.tpe.HotelManagementSystem.exception.GuestNotFoundException;
import com.tpe.HotelManagementSystem.service.GuestService;

import java.util.List;

public class GuestController {
    private final GuestService guestService = new GuestService();

    public Guest findById(Integer id) {
        try {
            Guest guest = guestService.findById(id);
            System.out.println(guest.toString());
            return guest;

        }catch (GuestNotFoundException e){
            System.err.println("Hata: " + e.getMessage());
            return null;
        }
    }
    public List<Guest> findAll() {
        try {
            List<Guest> guests = guestService.findAll();
            guests.forEach(guest -> System.out.println(guest.toString()));
            return guests;
        }catch (GuestNotFoundException e){
            System.err.println("Hata: " + e.getMessage());
            return null;
        }
    }
    public void create(Guest guest) {
        guestService.create(guest);
    }
    public void update(Guest guest) {
        guestService.update(guest);
    }
    public void delete(Integer id) {
        guestService.delete(id);
    }
}
