package Prac_09.composite;

import java.util.ArrayList;
import java.util.List;

public class Department extends OrganizationComponent {
    private List<OrganizationComponent> components;
    
    public Department(String name) {
        super(name);
        this.components = new ArrayList<>();
    }
    
    @Override
    public void add(OrganizationComponent component) {
        components.add(component);
    }
    
    @Override
    public void remove(OrganizationComponent component) {
        components.remove(component);
    }
    
    @Override
    public void display(int depth) {
        StringBuilder indent = new StringBuilder();
        for (int i = 0; i < depth; i++) {
            indent.append("  ");
        }
        System.out.println(indent + "Отдел: " + name);
        
        for (OrganizationComponent component : components) {
            component.display(depth + 1);
        }
    }
    
    @Override
    public double getBudget() {
        double totalBudget = 0;
        for (OrganizationComponent component : components) {
            totalBudget += component.getBudget();
        }
        return totalBudget;
    }
    
    @Override
    public int getEmployeeCount() {
        int totalCount = 0;
        for (OrganizationComponent component : components) {
            totalCount += component.getEmployeeCount();
        }
        return totalCount;
    }
    
    @Override
    public OrganizationComponent findEmployeeByName(String searchName) {
        for (OrganizationComponent component : components) {
            OrganizationComponent found = component.findEmployeeByName(searchName);
            if (found != null) {
                return found;
            }
        }
        return null;
    }
    
    @Override
    public List<OrganizationComponent> getAllEmployees() {
        List<OrganizationComponent> allEmployees = new ArrayList<>();
        for (OrganizationComponent component : components) {
            allEmployees.addAll(component.getAllEmployees());
        }
        return allEmployees;
    }
}