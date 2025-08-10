package com.tpe.HotelManagementSystem.test;

import com.tpe.HotelManagementSystem.domain.Guest;
import com.tpe.HotelManagementSystem.domain.Hotel;
import com.tpe.HotelManagementSystem.domain.Reservation;
import com.tpe.HotelManagementSystem.domain.Room;
import com.tpe.HotelManagementSystem.repository.GuestRepository;
import com.tpe.HotelManagementSystem.repository.HotelRepository;
import com.tpe.HotelManagementSystem.repository.ReservationRepository;
import com.tpe.HotelManagementSystem.repository.hibernate.GuestRepositoryHibernateImpl;
import com.tpe.HotelManagementSystem.repository.hibernate.HotelRepositoryHibernateImpl;
import com.tpe.HotelManagementSystem.repository.hibernate.ReservationRepositoryHibernateImpl;
import com.tpe.HotelManagementSystem.repository.hibernate.RoomRepositoryHibernateImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.*;

class ReservationServiceTest {

    private ReservationRepository reservationRepository;
    private HotelRepository hotelRepository;
    private GuestRepository guestRepository;
    private RoomRepositoryHibernateImpl roomRepository;

    @BeforeEach
    void setUp() {
        reservationRepository = new ReservationRepositoryHibernateImpl();
        hotelRepository = new HotelRepositoryHibernateImpl();
        guestRepository = new GuestRepositoryHibernateImpl();
        roomRepository = new RoomRepositoryHibernateImpl();
    }

    @Test
    void testCreateAndFindReservation() {
        // Önce gerekli entity'leri oluştur ve kaydet
        Hotel hotel = new Hotel();
        hotel.setName("Test Hotel");
        hotel.setLocation("Ankara");
        hotelRepository.create(hotel);
        
        Room room = new Room();
        room.setNumber(101);
        room.setType("Standard");
        room.setHotel(hotel);
        roomRepository.create(room);
        
        Guest guest = new Guest();
        guest.setName("Test Guest");
        guest.setEmail("test@email.com");
        guestRepository.create(guest);
        
        Reservation reservation = new Reservation();
        reservation.setGuest(guest);
        reservation.setRoom(room);
        reservation.setReservationDate(LocalDateTime.now());
        
        reservationRepository.create(reservation);

        Reservation foundReservation = reservationRepository.findById(reservation.getId());
        assertNotNull(foundReservation, "Reservation bulunamadı!");
        assertEquals(guest.getId(), foundReservation.getGuest().getId());
        assertEquals(room.getId(), foundReservation.getRoom().getId());
    }

    @Test
    void testUpdateReservation() {
        // Önce gerekli entity'leri oluştur ve kaydet
        Hotel hotel = new Hotel();
        hotel.setName("Test Hotel");
        hotel.setLocation("İstanbul");
        hotelRepository.create(hotel);
        
        Room room = new Room();
        room.setNumber(201);
        room.setType("Deluxe");
        room.setHotel(hotel);
        roomRepository.create(room);
        
        Guest guest = new Guest();
        guest.setName("Test Guest");
        guest.setEmail("test@email.com");
        guestRepository.create(guest);
        
        Reservation reservation = new Reservation();
        reservation.setGuest(guest);
        reservation.setRoom(room);
        reservation.setReservationDate(LocalDateTime.now());
        reservationRepository.create(reservation);

        // Yeni tarih ile güncelle
        LocalDateTime newDate = LocalDateTime.now().plusDays(1);
        reservation.setReservationDate(newDate);
        reservationRepository.update(reservation);

        Reservation updatedReservation = reservationRepository.findById(reservation.getId());
        assertNotNull(updatedReservation);
        assertEquals(newDate, updatedReservation.getReservationDate());
    }

    @Test
    void testDeleteReservation() {
        // Önce gerekli entity'leri oluştur ve kaydet
        Hotel hotel = new Hotel();
        hotel.setName("Test Hotel");
        hotel.setLocation("İzmir");
        hotelRepository.create(hotel);
        
        Room room = new Room();
        room.setNumber(301);
        room.setType("Standard");
        room.setHotel(hotel);
        roomRepository.create(room);
        
        Guest guest = new Guest();
        guest.setName("Test Guest");
        guest.setEmail("test@email.com");
        guestRepository.create(guest);
        
        Reservation reservation = new Reservation();
        reservation.setGuest(guest);
        reservation.setRoom(room);
        reservation.setReservationDate(LocalDateTime.now());
        reservationRepository.create(reservation);

        reservationRepository.delete(reservation.getId());

        Reservation deletedReservation = reservationRepository.findById(reservation.getId());
        assertNull(deletedReservation, "Reservation silinmedi!");
    }

    @Test
    void testFindAllReservations() {
        // Önce gerekli entity'leri oluştur ve kaydet
        Hotel hotel = new Hotel();
        hotel.setName("Test Hotel");
        hotel.setLocation("Bursa");
        hotelRepository.create(hotel);
        
        Room room1 = new Room();
        room1.setNumber(401);
        room1.setType("Standard");
        room1.setHotel(hotel);
        roomRepository.create(room1);
        
        Room room2 = new Room();
        room2.setNumber(402);
        room2.setType("Deluxe");
        room2.setHotel(hotel);
        roomRepository.create(room2);
        
        Guest guest1 = new Guest();
        guest1.setName("Guest 1");
        guest1.setEmail("guest1@email.com");
        guestRepository.create(guest1);
        
        Guest guest2 = new Guest();
        guest2.setName("Guest 2");
        guest2.setEmail("guest2@email.com");
        guestRepository.create(guest2);
        
        // İki reservation oluştur
        Reservation reservation1 = new Reservation();
        reservation1.setGuest(guest1);
        reservation1.setRoom(room1);
        reservation1.setReservationDate(LocalDateTime.now());
        
        Reservation reservation2 = new Reservation();
        reservation2.setGuest(guest2);
        reservation2.setRoom(room2);
        reservation2.setReservationDate(LocalDateTime.now().plusDays(1));
        
        reservationRepository.create(reservation1);
        reservationRepository.create(reservation2);

        var allReservations = reservationRepository.findAll();
        assertNotNull(allReservations);
        assertTrue(allReservations.size() >= 2, "En az 2 reservation bulunmalı!");
    }

    @Test
    void testReservationWithSpecificDate() {
        // Önce gerekli entity'leri oluştur ve kaydet
        Hotel hotel = new Hotel();
        hotel.setName("Test Hotel");
        hotel.setLocation("Antalya");
        hotelRepository.create(hotel);
        
        Room room = new Room();
        room.setNumber(501);
        room.setType("Suite");
        room.setHotel(hotel);
        roomRepository.create(room);
        
        Guest guest = new Guest();
        guest.setName("Test Guest");
        guest.setEmail("test@email.com");
        guestRepository.create(guest);
        
        // Belirli bir tarih ile reservation oluştur
        LocalDateTime specificDate = LocalDateTime.of(2024, 12, 25, 14, 30);
        Reservation reservation = new Reservation();
        reservation.setGuest(guest);
        reservation.setRoom(room);
        reservation.setReservationDate(specificDate);
        
        reservationRepository.create(reservation);

        Reservation foundReservation = reservationRepository.findById(reservation.getId());
        assertNotNull(foundReservation);
        assertEquals(specificDate, foundReservation.getReservationDate());
    }
}
