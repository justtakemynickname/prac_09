package Prac_09.facade;

public class HotelFacade {
    private RoomBookingSystem roomBooking;
    private RestaurantSystem restaurant;
    private EventManagementSystem eventManagement;
    private CleaningService cleaningService;
    private TaxiService taxiService;
    
    public HotelFacade() {
        this.roomBooking = new RoomBookingSystem();
        this.restaurant = new RestaurantSystem();
        this.eventManagement = new EventManagementSystem();
        this.cleaningService = new CleaningService();
        this.taxiService = new TaxiService();
    }
    
    public void bookRoomWithServices(int roomNumber, String dishName, String cleaningTime) {
        System.out.println("--- Бронирование номера с услугами ---");
        roomBooking.checkAvailability(roomNumber);
        roomBooking.bookRoom(roomNumber);
        restaurant.orderFood(dishName);
        cleaningService.scheduleCleaning(roomNumber, cleaningTime);
        System.out.println("Номер с услугами успешно забронирован\n");
    }
    
    public void organizeEventWithRooms(String hallName, String equipmentType, int[] roomNumbers) {
        System.out.println("--- Организация мероприятия ---");
        eventManagement.bookConferenceHall(hallName);
        eventManagement.orderEquipment(equipmentType);
        for (int roomNumber : roomNumbers) {
            roomBooking.bookRoom(roomNumber);
        }
        System.out.println("Мероприятие успешно организовано\n");
    }
    
    public void bookTableWithTaxi(int tableNumber, String destination) {
        System.out.println("--- Бронирование столика с вызовом такси ---");
        restaurant.bookTable(tableNumber);
        taxiService.callTaxi(destination);
        System.out.println("Столик забронирован, такси вызвано\n");
    }
    
    public void cancelRoomBooking(int roomNumber) {
        System.out.println("--- Отмена бронирования номера ---");
        roomBooking.cancelBooking(roomNumber);
        System.out.println("Бронирование отменено\n");
    }
    
    public void cancelTableBooking(int tableNumber) {
        System.out.println("--- Отмена бронирования столика ---");
        restaurant.cancelTableBooking(tableNumber);
        System.out.println("Бронирование столика отменено\n");
    }
    
    public void cancelEvent(String hallName) {
        System.out.println("--- Отмена мероприятия ---");
        eventManagement.cancelEvent(hallName);
        System.out.println("Мероприятие отменено\n");
    }
    
    public void requestCleaning(int roomNumber) {
        System.out.println("--- Уборка по запросу ---");
        cleaningService.performCleaning(roomNumber);
        System.out.println("Уборка выполнена\n");
    }
}