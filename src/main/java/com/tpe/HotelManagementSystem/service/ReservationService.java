package com.tpe.HotelManagementSystem.service;

import com.tpe.HotelManagementSystem.domain.Reservation;
import com.tpe.HotelManagementSystem.exception.ReservationNotFoundException;
import com.tpe.HotelManagementSystem.repository.ReservationRepository;
import com.tpe.HotelManagementSystem.repository.hibernate.ReservationRepositoryHibernateImpl;

import java.util.List;

public class ReservationService {
    private final ReservationRepository reservationRepository = new ReservationRepositoryHibernateImpl();

    public void create(Reservation reservation){
        reservationRepository.create(reservation);
        System.out.println("Reservation created");
    }
    public void update(Reservation reservation){
        reservationRepository.update(reservation);
        System.out.println("Reservation updated");
    }
    public Reservation findById(Integer id){
        Reservation reservation = reservationRepository.findById(id);
        if(reservation == null){
            throw  new ReservationNotFoundException("Reservation not found "+id);
        }
        System.out.println("Finding reservation by id");
        return reservation;
    }
    public List<Reservation> findAll(){
        List<Reservation> reservations = reservationRepository.findAll();
        if(reservations == null){
            throw  new ReservationNotFoundException("Reservations not found");
        }
        System.out.println("Finding all reservations");
        return reservations;
    }
    public void delete(Integer id){
        System.out.println("Deleting reservation by id");
        reservationRepository.delete(id);
    }

}
