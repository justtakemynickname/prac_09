package Prac_09.facade;

public class RestaurantSystem {
    public void bookTable(int tableNumber) {
        System.out.println("Столик " + tableNumber + " забронирован");
    }
    
    public void orderFood(String dishName) {
        System.out.println("Заказано блюдо: " + dishName);
    }
    
    public void cancelTableBooking(int tableNumber) {
        System.out.println("Бронирование столика " + tableNumber + " отменено");
    }
}