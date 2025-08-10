package com.tpe.HotelManagementSystem.service;

import com.tpe.HotelManagementSystem.domain.Guest;
import com.tpe.HotelManagementSystem.repository.GuestRepository;
import com.tpe.HotelManagementSystem.repository.hibernate.GuestRepositoryHibernateImpl;

import javax.persistence.EntityNotFoundException;
import java.util.List;

public class GuestService {
    private final GuestRepository guestRepository = new GuestRepositoryHibernateImpl();

    public Guest findById(Integer id) {
        Guest guest = guestRepository.findById(id);
        if(guest == null){
            throw new EntityNotFoundException("Guest not found "+id);
        }
        System.out.println("Guest found");
        return guest;
    }
    public List<Guest> findAll() {
        List<Guest> guests = guestRepository.findAll();
        if(guests == null){
            throw new EntityNotFoundException("Guest not found");
        }
        System.out.println("Guest found");
        return guests;
    }
    public void create(Guest guest) {
        guestRepository.create(guest);
        System.out.println("Guest created");
    }
    public void update(Guest guest) {
        guestRepository.update(guest);
        System.out.println("Guest updated");
    }
    public void delete(Integer id) {
        guestRepository.delete(id);
        System.out.println("Guest deleted");
    }
}
