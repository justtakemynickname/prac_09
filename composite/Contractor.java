package Prac_09.composite;

import java.util.ArrayList;
import java.util.List;

public class Contractor extends OrganizationComponent {
    private String position;
    private double payment;
    
    public Contractor(String name, String position, double payment) {
        super(name);
        this.position = position;
        this.payment = payment;
    }
    
    public String getPosition() {
        return position;
    }
    
    public double getPayment() {
        return payment;
    }
    
    @Override
    public void display(int depth) {
        StringBuilder indent = new StringBuilder();
        for (int i = 0; i < depth; i++) {
            indent.append("  ");
        }
        System.out.println(indent + "Контрактор: " + name + ", Должность: " + position + ", Оплата: " + payment + " (не включается в бюджет)");
    }
    
    @Override
    public double getBudget() {
        return 0;
    }
    
    @Override
    public int getEmployeeCount() {
        return 1;
    }
    
    @Override
    public OrganizationComponent findEmployeeByName(String searchName) {
        if (this.name.equalsIgnoreCase(searchName)) {
            return this;
        }
        return null;
    }
    
    @Override
    public List<OrganizationComponent> getAllEmployees() {
        List<OrganizationComponent> employees = new ArrayList<>();
        employees.add(this);
        return employees;
    }
}