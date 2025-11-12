package Prac_09.facade;

public class HotelDemo {
    public static void run() {
        System.out.println("=== Демонстрация паттерна Facade для гостиницы ===\n");
        
        HotelFacade hotel = new HotelFacade();
        
        hotel.bookRoomWithServices(101, "Завтрак", "10:00");
        
        int[] rooms = {201, 202, 203};
        hotel.organizeEventWithRooms("Конференц-зал А", "Проектор и микрофоны", rooms);
        
        hotel.bookTableWithTaxi(5, "Аэропорт");
        
        hotel.cancelRoomBooking(101);
        
        hotel.requestCleaning(202);
        
        hotel.cancelTableBooking(5);
        
        hotel.cancelEvent("Конференц-зал А");
    }
}