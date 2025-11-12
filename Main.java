package Prac_09;

import Prac_09.facade.HotelDemo;
import Prac_09.composite.OrganizationDemo;

public class Main {
    public static void main(String[] args) {
        HotelDemo.run();
        System.out.println("=".repeat(70) + "\n");
        OrganizationDemo.run();
    }
}