package Prac_09.facade;

public class RoomBookingSystem {
    public void bookRoom(int roomNumber) {
        System.out.println("Номер " + roomNumber + " забронирован");
    }
    
    public boolean checkAvailability(int roomNumber) {
        System.out.println("Проверка доступности номера " + roomNumber);
        return true;
    }
    
    public void cancelBooking(int roomNumber) {
        System.out.println("Бронирование номера " + roomNumber + " отменено");
    }
}