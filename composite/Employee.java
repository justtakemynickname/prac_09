package Prac_09.composite;

import java.util.ArrayList;
import java.util.List;

public class Employee extends OrganizationComponent {
    private String position;
    private double salary;
    
    public Employee(String name, String position, double salary) {
        super(name);
        this.position = position;
        this.salary = salary;
    }
    
    public String getPosition() {
        return position;
    }
    
    public double getSalary() {
        return salary;
    }
    
    public void setSalary(double salary) {
        this.salary = salary;
        System.out.println("Зарплата сотрудника " + name + " изменена на " + salary);
    }
    
    @Override
    public void display(int depth) {
        StringBuilder indent = new StringBuilder();
        for (int i = 0; i < depth; i++) {
            indent.append("  ");
        }
        System.out.println(indent + "Сотрудник: " + name + ", Должность: " + position + ", Зарплата: " + salary);
    }
    
    @Override
    public double getBudget() {
        return salary;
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