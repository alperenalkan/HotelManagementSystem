package com.tpe.HotelManagementSystem.repository;

import com.tpe.HotelManagementSystem.domain.Reservation;

import java.util.List;

public interface ReservationRepository {
    void create(Reservation reservation);
    Reservation findById(Integer id);
    void update(Reservation reservation);
    void delete(Integer id);
    List<Reservation> findAll();

}
