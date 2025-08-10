package com.tpe.HotelManagementSystem.service;

import com.tpe.HotelManagementSystem.domain.Room;
import com.tpe.HotelManagementSystem.exception.ReservationNotFoundException;
import com.tpe.HotelManagementSystem.exception.RoomNotFoundException;
import com.tpe.HotelManagementSystem.repository.RoomRepository;
import com.tpe.HotelManagementSystem.repository.hibernate.RoomRepositoryHibernateImpl;

import java.util.List;

public class RoomService {
    private final RoomRepository roomRepository= new RoomRepositoryHibernateImpl();

    public Room findById(Integer id){
        Room room = roomRepository.findById(id);
        if(room == null){
            throw new RoomNotFoundException("Room not found "+id);
        }
        return room;
    }
    public List<Room> findAll() {
        List<Room> rooms = roomRepository.findAll();
        if(rooms == null){
            throw new RoomNotFoundException("Room not found");
        }
        System.out.println("Hotel found");
        return rooms;

    }
    public void create(Room room){
        roomRepository.create(room);
        System.out.println("Room created");
    }
    public void update(Room room){
        roomRepository.update(room);
        System.out.println("Room updated");
    }
    public void delete(Integer id){
        roomRepository.delete(id);
        System.out.println("Room deleted");
    }


}
