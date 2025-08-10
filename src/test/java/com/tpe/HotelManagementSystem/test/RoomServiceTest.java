package com.tpe.HotelManagementSystem.test;

import com.tpe.HotelManagementSystem.domain.Hotel;
import com.tpe.HotelManagementSystem.domain.Room;
import com.tpe.HotelManagementSystem.repository.HotelRepository;
import com.tpe.HotelManagementSystem.repository.RoomRepository;
import com.tpe.HotelManagementSystem.repository.hibernate.HotelRepositoryHibernateImpl;
import com.tpe.HotelManagementSystem.repository.hibernate.RoomRepositoryHibernateImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class RoomServiceTest {

    private RoomRepository roomRepository;
    private HotelRepository hotelRepository;

    @BeforeEach
    void setUp() {
        roomRepository = new RoomRepositoryHibernateImpl();
        hotelRepository = new HotelRepositoryHibernateImpl();
    }

    @Test
    void testCreateAndFindRoom() {
        // Önce bir hotel oluştur ve kaydet
        Hotel hotel = new Hotel();
        hotel.setName("Test Hotel");
        hotel.setLocation("Ankara");
        hotelRepository.create(hotel);
        
        Room room = new Room();
        room.setNumber(101);
        room.setType("Standard");
        room.setHotel(hotel);
        
        roomRepository.create(room);

        Room foundRoom = roomRepository.findById(room.getId());
        assertNotNull(foundRoom, "Room bulunamadı!");
        assertEquals(101, foundRoom.getNumber());
        assertEquals("Standard", foundRoom.getType());
    }

    @Test
    void testUpdateRoom() {
        // Önce bir hotel oluştur ve kaydet
        Hotel hotel = new Hotel();
        hotel.setName("Test Hotel");
        hotel.setLocation("İstanbul");
        hotelRepository.create(hotel);
        
        Room room = new Room();
        room.setNumber(201);
        room.setType("Deluxe");
        room.setHotel(hotel);
        roomRepository.create(room);

        room.setType("Suite");
        roomRepository.update(room);

        Room updatedRoom = roomRepository.findById(room.getId());
        assertNotNull(updatedRoom);
        assertEquals("Suite", updatedRoom.getType());
    }

    @Test
    void testDeleteRoom() {
        // Önce bir hotel oluştur ve kaydet
        Hotel hotel = new Hotel();
        hotel.setName("Test Hotel");
        hotel.setLocation("İzmir");
        hotelRepository.create(hotel);
        
        Room room = new Room();
        room.setNumber(301);
        room.setType("Standard");
        room.setHotel(hotel);
        roomRepository.create(room);

        roomRepository.delete(room.getId());

        Room deletedRoom = roomRepository.findById(room.getId());
        assertNull(deletedRoom, "Room silinmedi!");
    }

    @Test
    void testFindAllRooms() {
        // Önce bir hotel oluştur ve kaydet
        Hotel hotel = new Hotel();
        hotel.setName("Test Hotel");
        hotel.setLocation("Bursa");
        hotelRepository.create(hotel);
        
        // Birkaç room oluştur
        Room room1 = new Room();
        room1.setNumber(401);
        room1.setType("Standard");
        room1.setHotel(hotel);
        
        Room room2 = new Room();
        room2.setNumber(402);
        room2.setType("Deluxe");
        room2.setHotel(hotel);
        
        roomRepository.create(room1);
        roomRepository.create(room2);

        var allRooms = roomRepository.findAll();
        assertNotNull(allRooms);
        assertTrue(allRooms.size() >= 2, "En az 2 room bulunmalı!");
    }
}
