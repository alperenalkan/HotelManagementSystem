package com.tpe.HotelManagementSystem.test;

import com.tpe.HotelManagementSystem.domain.Hotel;
import com.tpe.HotelManagementSystem.repository.HotelRepository;
import com.tpe.HotelManagementSystem.repository.hibernate.HotelRepositoryHibernateImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class HotelServiceTest {

    private HotelRepository hotelRepository;

    @BeforeEach
    void setUp() {
        hotelRepository = new HotelRepositoryHibernateImpl();
    }

    @Test
    void testCreateAndFindHotel() {
        Hotel hotel = new Hotel();
        hotel.setName("Test Hotel");
        hotel.setLocation("Ankara");
        hotelRepository.create(hotel);

        Hotel foundHotel = hotelRepository.findById(hotel.getId());
        assertNotNull(foundHotel, "Hotel bulunamadı!");
        assertEquals("Test Hotel", foundHotel.getName());
    }

    @Test
    void testUpdateHotel() {
        Hotel hotel = new Hotel();
        hotel.setName("Old Name");
        hotel.setLocation("İstanbul");
        hotelRepository.create(hotel);

        hotel.setName("New Name");
        hotelRepository.update(hotel);

        Hotel updatedHotel = hotelRepository.findById(hotel.getId());
        assertNotNull(updatedHotel);
        assertEquals("New Name", updatedHotel.getName());
    }

    @Test
    void testDeleteHotel() {
        Hotel hotel = new Hotel();
        hotel.setName("To Delete");
        hotel.setLocation("İzmir");
        hotelRepository.create(hotel);

        hotelRepository.delete(hotel.getId());  // Burada id gönderiyoruz

        Hotel deletedHotel = hotelRepository.findById(hotel.getId());
        assertNull(deletedHotel, "Hotel silinmedi!");
    }
}
