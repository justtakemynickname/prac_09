package Prac_09.composite;

import java.util.ArrayList;
import java.util.List;

public abstract class OrganizationComponent {
    protected String name;
    
    public OrganizationComponent(String name) {
        this.name = name;
    }
    
    public String getName() {
        return name;
    }
    
    public abstract void display(int depth);
    
    public abstract double getBudget();
    
    public abstract int getEmployeeCount();
    
    public void add(OrganizationComponent component) {
        throw new UnsupportedOperationException();
    }
    
    public void remove(OrganizationComponent component) {
        throw new UnsupportedOperationException();
    }
    
    public OrganizationComponent findEmployeeByName(String name) {
        return null;
    }
    
    public List<OrganizationComponent> getAllEmployees() {
        return new ArrayList<>();
    }
}