package com.tpe.HotelManagementSystem.runner;

import com.tpe.HotelManagementSystem.domain.*;
import com.tpe.HotelManagementSystem.repository.*;
import com.tpe.HotelManagementSystem.service.*;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Scanner;

public class Main {
    private static final Scanner scanner = new Scanner(System.in);
    private static final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
    
    // Service instances
    private static final HotelService hotelService = new HotelService();
    private static final RoomService roomService = new RoomService();
    private static final GuestService guestService = new GuestService();
    private static final ReservationService reservationService = new ReservationService();

    public static void main(String[] args) {
        System.out.println("🏨 Hotel Management System'e Hoş Geldiniz! 🏨");
        
        while (true) {
            showMainMenu();
            int choice = getIntInput("Seçiminizi yapın: ");
            
            switch (choice) {
                case 1:
                    hotelOperations();
                    break;
                case 2:
                    roomOperations();
                    break;
                case 3:
                    guestOperations();
                    break;
                case 4:
                    reservationOperations();
                    break;
                case 0:
                    System.out.println("👋 Sistemden çıkılıyor... İyi günler!");
                    scanner.close();
                    System.exit(0);
                default:
                    System.out.println("❌ Geçersiz seçim! Lütfen tekrar deneyin.");
            }
            
            System.out.println("\n" + "=".repeat(50) + "\n");
        }
    }
    
    private static void showMainMenu() {
        System.out.println("\n📋 ANA MENÜ");
        System.out.println("1. 🏨 Hotel İşlemleri");
        System.out.println("2. 🚪 Oda İşlemleri");
        System.out.println("3. 👤 Misafir İşlemleri");
        System.out.println("4. 📅 Rezervasyon İşlemleri");
        System.out.println("0. 🚪 Çıkış");
    }
    
    private static void hotelOperations() {
        while (true) {
            System.out.println("\n🏨 HOTEL İŞLEMLERİ");
            System.out.println("1. Yeni Hotel Ekle");
            System.out.println("2. Hotel Bilgilerini Güncelle");
            System.out.println("3. Hotel Sil");
            System.out.println("4. Tüm Hotelleri Listele");
            System.out.println("5. ID ile Hotel Bul");
            System.out.println("0. Ana Menüye Dön");
            
            int choice = getIntInput("Seçiminizi yapın: ");
            
            switch (choice) {
                case 1:
                    addHotel();
                    break;
                case 2:
                    updateHotel();
                    break;
                case 3:
                    deleteHotel();
                    break;
                case 4:
                    listAllHotels();
                    break;
                case 5:
                    findHotelById();
                    break;
                case 0:
                    return;
                default:
                    System.out.println("❌ Geçersiz seçim!");
            }
        }
    }
    
    private static void roomOperations() {
        while (true) {
            System.out.println("\n🚪 ODA İŞLEMLERİ");
            System.out.println("1. Yeni Oda Ekle");
            System.out.println("2. Oda Bilgilerini Güncelle");
            System.out.println("3. Oda Sil");
            System.out.println("4. Tüm Odaları Listele");
            System.out.println("5. ID ile Oda Bul");
            System.out.println("0. Ana Menüye Dön");
            
            int choice = getIntInput("Seçiminizi yapın: ");
            
            switch (choice) {
                case 1:
                    addRoom();
                    break;
                case 2:
                    updateRoom();
                    break;
                case 3:
                    deleteRoom();
                    break;
                case 4:
                    listAllRooms();
                    break;
                case 5:
                    findRoomById();
                    break;
                case 0:
                    return;
                default:
                    System.out.println("❌ Geçersiz seçim!");
            }
        }
    }
    
    private static void guestOperations() {
        while (true) {
            System.out.println("\n👤 MİSAFİR İŞLEMLERİ");
            System.out.println("1. Yeni Misafir Ekle");
            System.out.println("2. Misafir Bilgilerini Güncelle");
            System.out.println("3. Misafir Sil");
            System.out.println("4. Tüm Misafirleri Listele");
            System.out.println("5. ID ile Misafir Bul");
            System.out.println("0. Ana Menüye Dön");
            
            int choice = getIntInput("Seçiminizi yapın: ");
            
            switch (choice) {
                case 1:
                    addGuest();
                    break;
                case 2:
                    updateGuest();
                    break;
                case 3:
                    deleteGuest();
                    break;
                case 4:
                    listAllGuests();
                    break;
                case 5:
                    findGuestById();
                    break;
                case 0:
                    return;
                default:
                    System.out.println("❌ Geçersiz seçim!");
            }
        }
    }
    
    private static void reservationOperations() {
        while (true) {
            System.out.println("\n📅 REZERVASYON İŞLEMLERİ");
            System.out.println("1. Yeni Rezervasyon Ekle");
            System.out.println("2. Rezervasyon Bilgilerini Güncelle");
            System.out.println("3. Rezervasyon Sil");
            System.out.println("4. Tüm Rezervasyonları Listele");
            System.out.println("5. ID ile Rezervasyon Bul");
            System.out.println("6. Belirli Tarihte Rezervasyon Ara");
            System.out.println("0. Ana Menüye Dön");
            
            int choice = getIntInput("Seçiminizi yapın: ");
            
            switch (choice) {
                case 1:
                    addReservation();
                    break;
                case 2:
                    updateReservation();
                    break;
                case 3:
                    deleteReservation();
                    break;
                case 4:
                    listAllReservations();
                    break;
                case 5:
                    findReservationById();
                    break;
                case 6:
                    findReservationByDate();
                    break;
                case 0:
                    return;
                default:
                    System.out.println("❌ Geçersiz seçim!");
            }
        }
    }
    
    // Hotel methods
    private static void addHotel() {
        System.out.println("\n🏨 YENİ HOTEL EKLEME");
        Hotel hotel = new Hotel();
        
        System.out.print("Hotel Adı: ");
        hotel.setName(scanner.nextLine());
        
        System.out.print("Konum: ");
        hotel.setLocation(scanner.nextLine());
        
        try {
            hotelService.create(hotel);
            System.out.println("✅ Hotel başarıyla eklendi! ID: " + hotel.getId());
        } catch (Exception e) {
            System.out.println("❌ Hotel eklenirken hata: " + e.getMessage());
        }
    }
    
    private static void updateHotel() {
        Long id = getLongInput("Güncellenecek Hotel ID: ");
        try {
            Hotel hotel = hotelService.findById(id.intValue());
            if (hotel != null) {
                System.out.println("Mevcut bilgiler: " + hotel);
                
                System.out.print("Yeni Hotel Adı (boş bırakılırsa değişmez): ");
                String name = scanner.nextLine();
                if (!name.trim().isEmpty()) {
                    hotel.setName(name);
                }
                
                System.out.print("Yeni Konum (boş bırakılırsa değişmez): ");
                String location = scanner.nextLine();
                if (!location.trim().isEmpty()) {
                    hotel.setLocation(location);
                }
                
                hotelService.update(hotel);
                System.out.println("✅ Hotel başarıyla güncellendi!");
            } else {
                System.out.println("❌ Hotel bulunamadı!");
            }
        } catch (Exception e) {
            System.out.println("❌ Hotel güncellenirken hata: " + e.getMessage());
        }
    }
    
    private static void deleteHotel() {
        Long id = getLongInput("Silinecek Hotel ID: ");
        try {
            Hotel hotel = hotelService.findById(id.intValue());
            if (hotel != null) {
                hotelService.delete(id.intValue());
                System.out.println("✅ Hotel başarıyla silindi!");
            } else {
                System.out.println("❌ Hotel bulunamadı!");
            }
        } catch (Exception e) {
            System.out.println("❌ Hotel silinirken hata: " + e.getMessage());
        }
    }
    
    private static void listAllHotels() {
        try {
            List<Hotel> hotels = hotelService.findAll();
            if (hotels.isEmpty()) {
                System.out.println("📭 Henüz hiç hotel bulunmuyor.");
            } else {
                System.out.println("\n🏨 TÜM HOTELLER:");
                for (Hotel hotel : hotels) {
                    System.out.println("ID: " + hotel.getId() + ", Ad: " + hotel.getName() + ", Konum: " + hotel.getLocation());
                }
            }
        } catch (Exception e) {
            System.out.println("❌ Hoteller listelenirken hata: " + e.getMessage());
        }
    }
    
    private static void findHotelById() {
        Long id = getLongInput("Aranacak Hotel ID: ");
        try {
            Hotel hotel = hotelService.findById(id.intValue());
            if (hotel != null) {
                System.out.println("✅ Hotel bulundu: ID: " + hotel.getId() + ", Ad: " + hotel.getName() + ", Konum: " + hotel.getLocation());
            } else {
                System.out.println("❌ Hotel bulunamadı!");
            }
        } catch (Exception e) {
            System.out.println("❌ Hotel aranırken hata: " + e.getMessage());
        }
    }
    
    // Room methods
    private static void addRoom() {
        System.out.println("\n🚪 YENİ ODA EKLEME");
        
        // Önce hotel seçimi
        listAllHotels();
        Long hotelId = getLongInput("Oda eklenecek Hotel ID: ");
        
        try {
            Hotel hotel = hotelService.findById(hotelId.intValue());
            if (hotel == null) {
                System.out.println("❌ Hotel bulunamadı!");
                return;
            }
            
            Room room = new Room();
            room.setNumber(getIntInput("Oda Numarası: "));
            
            System.out.print("Oda Tipi: ");
            room.setType(scanner.nextLine());
            
            room.setHotel(hotel);
            
            roomService.create(room);
            System.out.println("✅ Oda başarıyla eklendi! ID: " + room.getId());
        } catch (Exception e) {
            System.out.println("❌ Oda eklenirken hata: " + e.getMessage());
        }
    }
    
    private static void updateRoom() {
        Long id = getLongInput("Güncellenecek Oda ID: ");
        try {
            Room room = roomService.findById(id.intValue());
            if (room != null) {
                System.out.println("Mevcut bilgiler: ID: " + room.getId() + ", Numara: " + room.getNumber() + ", Tip: " + room.getType() + ", Hotel: " + room.getHotel().getName());
                
                room.setNumber(getIntInput("Yeni Oda Numarası: "));
                
                System.out.print("Yeni Oda Tipi: ");
                room.setType(scanner.nextLine());
                
                roomService.update(room);
                System.out.println("✅ Oda başarıyla güncellendi!");
            } else {
                System.out.println("❌ Oda bulunamadı!");
            }
        } catch (Exception e) {
            System.out.println("❌ Oda güncellenirken hata: " + e.getMessage());
        }
    }
    
    private static void deleteRoom() {
        Long id = getLongInput("Silinecek Oda ID: ");
        try {
            Room room = roomService.findById(id.intValue());
            if (room != null) {
                roomService.delete(id.intValue());
                System.out.println("✅ Oda başarıyla silindi!");
            } else {
                System.out.println("❌ Oda bulunamadı!");
            }
        } catch (Exception e) {
            System.out.println("❌ Oda silinirken hata: " + e.getMessage());
        }
    }
    
    private static void listAllRooms() {
        try {
            List<Room> rooms = roomService.findAll();
            if (rooms.isEmpty()) {
                System.out.println("📭 Henüz hiç oda bulunmuyor.");
            } else {
                System.out.println("\n🚪 TÜM ODALAR:");
                for (Room room : rooms) {
                    System.out.println("ID: " + room.getId() + ", Numara: " + room.getNumber() + ", Tip: " + room.getType() + ", Hotel: " + room.getHotel().getName());
                }
            }
        } catch (Exception e) {
            System.out.println("❌ Odalar listelenirken hata: " + e.getMessage());
        }
    }
    
    private static void findRoomById() {
        Long id = getLongInput("Aranacak Oda ID: ");
        try {
            Room room = roomService.findById(id.intValue());
            if (room != null) {
                System.out.println("✅ Oda bulundu: ID: " + room.getId() + ", Numara: " + room.getNumber() + ", Tip: " + room.getType() + ", Hotel: " + room.getHotel().getName());
            } else {
                System.out.println("❌ Oda bulunamadı!");
            }
        } catch (Exception e) {
            System.out.println("❌ Oda aranırken hata: " + e.getMessage());
        }
    }
    
    // Guest methods
    private static void addGuest() {
        System.out.println("\n👤 YENİ MİSAFİR EKLEME");
        Guest guest = new Guest();
        
        System.out.print("Misafir Adı: ");
        guest.setName(scanner.nextLine());
        
        System.out.print("Email: ");
        guest.setEmail(scanner.nextLine());
        
        try {
            guestService.create(guest);
            System.out.println("✅ Misafir başarıyla eklendi! ID: " + guest.getId());
        } catch (Exception e) {
            System.out.println("❌ Misafir eklenirken hata: " + e.getMessage());
        }
    }
    
    private static void updateGuest() {
        Long id = getLongInput("Güncellenecek Misafir ID: ");
        try {
            Guest guest = guestService.findById(id.intValue());
            if (guest != null) {
                System.out.println("Mevcut bilgiler: ID: " + guest.getId() + ", Ad: " + guest.getName() + ", Email: " + guest.getEmail());
                
                System.out.print("Yeni Misafir Adı (boş bırakılırsa değişmez): ");
                String name = scanner.nextLine();
                if (!name.trim().isEmpty()) {
                    guest.setName(name);
                }
                
                System.out.print("Yeni Email (boş bırakılırsa değişmez): ");
                String email = scanner.nextLine();
                if (!email.trim().isEmpty()) {
                    guest.setEmail(email);
                }
                
                guestService.update(guest);
                System.out.println("✅ Misafir başarıyla güncellendi!");
            } else {
                System.out.println("❌ Misafir bulunamadı!");
            }
        } catch (Exception e) {
            System.out.println("❌ Misafir güncellenirken hata: " + e.getMessage());
        }
    }
    
    private static void deleteGuest() {
        Long id = getLongInput("Silinecek Misafir ID: ");
        try {
            Guest guest = guestService.findById(id.intValue());
            if (guest != null) {
                guestService.delete(id.intValue());
                System.out.println("✅ Misafir başarıyla silindi!");
            } else {
                System.out.println("❌ Misafir bulunamadı!");
            }
        } catch (Exception e) {
            System.out.println("❌ Misafir silinirken hata: " + e.getMessage());
        }
    }
    
    private static void listAllGuests() {
        try {
            List<Guest> guests = guestService.findAll();
            if (guests.isEmpty()) {
                System.out.println("📭 Henüz hiç misafir bulunmuyor.");
            } else {
                System.out.println("\n👤 TÜM MİSAFİRLER:");
                for (Guest guest : guests) {
                    System.out.println("ID: " + guest.getId() + ", Ad: " + guest.getName() + ", Email: " + guest.getEmail());
                }
            }
        } catch (Exception e) {
            System.out.println("❌ Misafirler listelenirken hata: " + e.getMessage());
        }
    }
    
    private static void findGuestById() {
        Long id = getLongInput("Aranacak Misafir ID: ");
        try {
            Guest guest = guestService.findById(id.intValue());
            if (guest != null) {
                System.out.println("✅ Misafir bulundu: ID: " + guest.getId() + ", Ad: " + guest.getName() + ", Email: " + guest.getEmail());
            } else {
                System.out.println("❌ Misafir bulunamadı!");
            }
        } catch (Exception e) {
            System.out.println("❌ Misafir aranırken hata: " + e.getMessage());
        }
    }
    
    // Reservation methods
    private static void addReservation() {
        System.out.println("\n📅 YENİ REZERVASYON EKLEME");
        
        // Önce misafir seçimi
        listAllGuests();
        Long guestId = getLongInput("Rezervasyon yapılacak Misafir ID: ");
        
        // Sonra oda seçimi
        listAllRooms();
        Long roomId = getLongInput("Rezervasyon yapılacak Oda ID: ");
        
        try {
            Guest guest = guestService.findById(guestId.intValue());
            Room room = roomService.findById(roomId.intValue());
            
            if (guest == null || room == null) {
                System.out.println("❌ Misafir veya Oda bulunamadı!");
                return;
            }
            
            Reservation reservation = new Reservation();
            reservation.setGuest(guest);
            reservation.setRoom(room);
            reservation.setReservationDate(LocalDateTime.now());
            
            reservationService.create(reservation);
            System.out.println("✅ Rezervasyon başarıyla eklendi! ID: " + reservation.getId());
        } catch (Exception e) {
            System.out.println("❌ Rezervasyon eklenirken hata: " + e.getMessage());
        }
    }
    
    private static void updateReservation() {
        Long id = getLongInput("Güncellenecek Rezervasyon ID: ");
        try {
            Reservation reservation = reservationService.findById(id.intValue());
            if (reservation != null) {
                System.out.println("Mevcut bilgiler: ID: " + reservation.getId() + ", Misafir: " + reservation.getGuest().getName() + ", Oda: " + reservation.getRoom().getNumber() + ", Tarih: " + reservation.getReservationDate().format(formatter));
                
                // Misafir güncelleme
                listAllGuests();
                Long guestId = getLongInput("Yeni Misafir ID (0 = değiştirme): ");
                if (guestId != 0) {
                    Guest guest = guestService.findById(guestId.intValue());
                    if (guest != null) {
                        reservation.setGuest(guest);
                    }
                }
                
                // Oda güncelleme
                listAllRooms();
                Long roomId = getLongInput("Yeni Oda ID (0 = değiştirme): ");
                if (roomId != 0) {
                    Room room = roomService.findById(roomId.intValue());
                    if (room != null) {
                        reservation.setRoom(room);
                    }
                }
                
                reservationService.update(reservation);
                System.out.println("✅ Rezervasyon başarıyla güncellendi!");
            } else {
                System.out.println("❌ Rezervasyon bulunamadı!");
            }
        } catch (Exception e) {
            System.out.println("❌ Rezervasyon güncellenirken hata: " + e.getMessage());
        }
    }
    
    private static void deleteReservation() {
        Long id = getLongInput("Silinecek Rezervasyon ID: ");
        try {
            Reservation reservation = reservationService.findById(id.intValue());
            if (reservation != null) {
                reservationService.delete(id.intValue());
                System.out.println("✅ Rezervasyon başarıyla silindi!");
            } else {
                System.out.println("❌ Rezervasyon bulunamadı!");
            }
        } catch (Exception e) {
            System.out.println("❌ Rezervasyon silinirken hata: " + e.getMessage());
        }
    }
    
    private static void listAllReservations() {
        try {
            List<Reservation> reservations = reservationService.findAll();
            if (reservations.isEmpty()) {
                System.out.println("📭 Henüz hiç rezervasyon bulunmuyor.");
            } else {
                System.out.println("\n📅 TÜM REZERVASYONLAR:");
                for (Reservation reservation : reservations) {
                    System.out.println("ID: " + reservation.getId() + ", Misafir: " + reservation.getGuest().getName() + ", Oda: " + reservation.getRoom().getNumber() + ", Tarih: " + reservation.getReservationDate().format(formatter));
                }
            }
        } catch (Exception e) {
            System.out.println("❌ Rezervasyonlar listelenirken hata: " + e.getMessage());
        }
    }
    
    private static void findReservationById() {
        Long id = getLongInput("Aranacak Rezervasyon ID: ");
        try {
            Reservation reservation = reservationService.findById(id.intValue());
            if (reservation != null) {
                System.out.println("✅ Rezervasyon bulundu: ID: " + reservation.getId() + ", Misafir: " + reservation.getGuest().getName() + ", Oda: " + reservation.getRoom().getNumber() + ", Tarih: " + reservation.getReservationDate().format(formatter));
            } else {
                System.out.println("❌ Rezervasyon bulunamadı!");
            }
        } catch (Exception e) {
            System.out.println("❌ Rezervasyon aranırken hata: " + e.getMessage());
        }
    }
    
    private static void findReservationByDate() {
        System.out.println("📅 Belirli tarihte rezervasyon arama");
        System.out.println("Bu özellik henüz mevcut değil.");
        System.out.println("Tüm rezervasyonları listelemek için '4' seçeneğini kullanabilirsiniz.");
    }
    
    // Utility methods
    private static int getIntInput(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                return Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("❌ Lütfen geçerli bir sayı girin!");
            }
        }
    }
    
    private static Long getLongInput(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                return Long.parseLong(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("❌ Lütfen geçerli bir sayı girin!");
            }
        }
    }
} 