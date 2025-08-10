package com.tpe.HotelManagementSystem.controller;

import com.tpe.HotelManagementSystem.domain.Reservation;
import com.tpe.HotelManagementSystem.exception.ReservationNotFoundException;
import com.tpe.HotelManagementSystem.service.ReservationService;

import java.util.List;

public class ReservationController {
    private final ReservationService reservationService=new ReservationService();

    public Reservation findById(Integer id) {
       try {
           Reservation reservation = reservationService.findById(id);
           System.out.println(reservation.toString());
           return reservation;
       }catch (ReservationNotFoundException e) {
           System.err.println("Hata: " + e.getMessage());
           return null;
       }
    }
    public List<Reservation> findAll() {
        try {
            List<Reservation> reservations = reservationService.findAll();
            reservations.forEach(reservation -> System.out.println(reservation.toString()));
            return reservations;
        }catch (ReservationNotFoundException e) {
            System.err.println("Hata: " + e.getMessage());
            return null;
        }
    }
    public void create(Reservation reservation) {
        reservationService.create(reservation);
    }
    public void update(Reservation reservation) {
        reservationService.update(reservation);
    }
    public void delete(Integer id) {
        reservationService.delete(id);
    }
}
