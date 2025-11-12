package Prac_09.composite;

import java.util.List;

public class OrganizationDemo {
    public static void run() {
        System.out.println("=== Демонстрация паттерна Composite для организации ===\n");
        
        Department company = new Department("Компания ABC");
        
        Department itDepartment = new Department("IT отдел");
        Employee dev1 = new Employee("Иван Иванов", "Разработчик", 80000);
        Employee dev2 = new Employee("Петр Петров", "Разработчик", 75000);
        Employee manager1 = new Employee("Мария Сидорова", "Менеджер проекта", 90000);
        Contractor contractor1 = new Contractor("Алексей Смирнов", "Фрилансер", 50000);
        
        itDepartment.add(dev1);
        itDepartment.add(dev2);
        itDepartment.add(manager1);
        itDepartment.add(contractor1);
        
        Department hrDepartment = new Department("HR отдел");
        Employee hr1 = new Employee("Ольга Кузнецова", "HR-менеджер", 60000);
        Employee hr2 = new Employee("Анна Волкова", "Рекрутер", 55000);
        
        hrDepartment.add(hr1);
        hrDepartment.add(hr2);
        
        Department salesDepartment = new Department("Отдел продаж");
        Employee sales1 = new Employee("Дмитрий Морозов", "Менеджер по продажам", 70000);
        Contractor contractor2 = new Contractor("Елена Новикова", "Консультант", 40000);
        
        salesDepartment.add(sales1);
        salesDepartment.add(contractor2);
        
        company.add(itDepartment);
        company.add(hrDepartment);
        company.add(salesDepartment);
        
        System.out.println("--- Структура организации ---");
        company.display(0);
        
        System.out.println("\n--- Бюджет и количество сотрудников ---");
        System.out.println("Общий бюджет компании: " + company.getBudget());
        System.out.println("Общее количество сотрудников: " + company.getEmployeeCount());
        
        System.out.println("\nБюджет IT отдела: " + itDepartment.getBudget());
        System.out.println("Количество сотрудников в IT отделе: " + itDepartment.getEmployeeCount());
        
        System.out.println("\n--- Изменение зарплаты ---");
        dev1.setSalary(85000);
        System.out.println("Новый бюджет IT отдела: " + itDepartment.getBudget());
        System.out.println("Новый бюджет компании: " + company.getBudget());
        
        System.out.println("\n--- Поиск сотрудника ---");
        OrganizationComponent found = company.findEmployeeByName("Мария Сидорова");
        if (found != null) {
            System.out.println("Найден сотрудник:");
            found.display(0);
        }
        
        System.out.println("\n--- Список всех сотрудников IT отдела ---");
        List<OrganizationComponent> itEmployees = itDepartment.getAllEmployees();
        for (OrganizationComponent emp : itEmployees) {
            emp.display(0);
        }
        
        System.out.println();
    }
}