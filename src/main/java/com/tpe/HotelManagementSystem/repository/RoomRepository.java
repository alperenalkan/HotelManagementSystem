package com.tpe.HotelManagementSystem.repository;

import com.tpe.HotelManagementSystem.domain.Room;

import java.util.List;

public interface RoomRepository {
    void create(Room room);
    Room findById(Integer id);
    void update(Room room);
    void delete(Integer id);
    List<Room> findAll();
}
