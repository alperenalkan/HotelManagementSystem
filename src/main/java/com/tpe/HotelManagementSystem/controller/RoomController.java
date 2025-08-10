package com.tpe.HotelManagementSystem.controller;

import com.tpe.HotelManagementSystem.domain.Room;
import com.tpe.HotelManagementSystem.exception.RoomNotFoundException;
import com.tpe.HotelManagementSystem.service.RoomService;

import java.util.List;

public class RoomController {
    private final RoomService roomService=new RoomService();

    public Room findById(Integer id){
        try {
            Room room=roomService.findById(id);
            System.out.println(room.toString());
            return room;
        }catch (RoomNotFoundException e){
            System.err.println("Hata: " + e.getMessage());
            return null;
        }
    }
    public List<Room> findAll(){
        try {
            List<Room> rooms=roomService.findAll();
            rooms.forEach(room -> System.out.println(room.toString()));
            return rooms;
        }catch (RoomNotFoundException e){
            System.err.println("Hata: " + e.getMessage());
            return null;
        }
    }
    public void create(Room room){
        roomService.create(room);
    }
    public void update(Room room){
        roomService.update(room);
    }
    public void delete(Integer id){
        roomService.delete(id);
    }
}
