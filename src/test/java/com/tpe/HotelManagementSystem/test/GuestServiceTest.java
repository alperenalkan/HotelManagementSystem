package com.tpe.HotelManagementSystem.test;

import com.tpe.HotelManagementSystem.domain.Guest;
import com.tpe.HotelManagementSystem.repository.GuestRepository;
import com.tpe.HotelManagementSystem.repository.hibernate.GuestRepositoryHibernateImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class GuestServiceTest {

    private GuestRepository guestRepository;

    @BeforeEach
    void setUp() {
        guestRepository = new GuestRepositoryHibernateImpl();
    }

    @Test
    void testCreateAndFindGuest() {
        Guest guest = new Guest();
        guest.setName("Ahmet Yılmaz");
        guest.setEmail("ahmet@email.com");
        
        guestRepository.create(guest);

        Guest foundGuest = guestRepository.findById(guest.getId());
        assertNotNull(foundGuest, "Guest bulunamadı!");
        assertEquals("Ahmet Yılmaz", foundGuest.getName());
        assertEquals("ahmet@email.com", foundGuest.getEmail());
    }

    @Test
    void testUpdateGuest() {
        Guest guest = new Guest();
        guest.setName("Fatma Demir");
        guest.setEmail("fatma@email.com");
        guestRepository.create(guest);

        guest.setEmail("fatma.demir@yeniemail.com");
        guestRepository.update(guest);

        Guest updatedGuest = guestRepository.findById(guest.getId());
        assertNotNull(updatedGuest);
        assertEquals("fatma.demir@yeniemail.com", updatedGuest.getEmail());
    }

    @Test
    void testDeleteGuest() {
        Guest guest = new Guest();
        guest.setName("Mehmet Kaya");
        guest.setEmail("mehmet@email.com");
        guestRepository.create(guest);

        guestRepository.delete(guest.getId());

        Guest deletedGuest = guestRepository.findById(guest.getId());
        assertNull(deletedGuest, "Guest silinmedi!");
    }

    @Test
    void testFindAllGuests() {
        // Birkaç guest oluştur
        Guest guest1 = new Guest();
        guest1.setName("Ali Veli");
        guest1.setEmail("ali@email.com");
        
        Guest guest2 = new Guest();
        guest2.setName("Ayşe Fatma");
        guest2.setEmail("ayse@email.com");
        
        guestRepository.create(guest1);
        guestRepository.create(guest2);

        var allGuests = guestRepository.findAll();
        assertNotNull(allGuests);
        assertTrue(allGuests.size() >= 2, "En az 2 guest bulunmalı!");
    }

    @Test
    void testGuestWithSpecialCharacters() {
        Guest guest = new Guest();
        guest.setName("Şükrü Öğretmen");
        guest.setEmail("şükrü@türkçe.com");
        
        guestRepository.create(guest);

        Guest foundGuest = guestRepository.findById(guest.getId());
        assertNotNull(foundGuest);
        assertEquals("Şükrü Öğretmen", foundGuest.getName());
        assertEquals("şükrü@türkçe.com", foundGuest.getEmail());
    }
}
