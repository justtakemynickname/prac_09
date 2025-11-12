package Prac_09.facade;

public class CleaningService {
    public void scheduleCleaning(int roomNumber, String time) {
        System.out.println("Уборка номера " + roomNumber + " запланирована на " + time);
    }
    
    public void performCleaning(int roomNumber) {
        System.out.println("Уборка номера " + roomNumber + " выполнена");
    }
}