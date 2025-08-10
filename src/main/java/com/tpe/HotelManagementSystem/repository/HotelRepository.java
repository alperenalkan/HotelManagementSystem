package com.tpe.HotelManagementSystem.repository;

import com.tpe.HotelManagementSystem.domain.Hotel;
import java.util.List;

public interface HotelRepository {
    void create(Hotel hotel);
    Hotel findById(Integer id);
    void update(Hotel hotel);
    void delete(Integer id);
    List<Hotel> findAll();
}
