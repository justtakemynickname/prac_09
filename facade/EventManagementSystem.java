package Prac_09.facade;

public class EventManagementSystem {
    public void bookConferenceHall(String hallName) {
        System.out.println("Конференц-зал '" + hallName + "' забронирован");
    }
    
    public void orderEquipment(String equipmentType) {
        System.out.println("Оборудование заказано: " + equipmentType);
    }
    
    public void cancelEvent(String hallName) {
        System.out.println("Мероприятие в зале '" + hallName + "' отменено");
    }
}