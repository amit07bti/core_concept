package stream_api_models;

import java.util.ArrayList;
import java.util.List;

public class DataBase {
    public static List<Employee> getEmployees() {
        List<Employee> employees = new ArrayList<>();

        // Add diverse employee data
        employees.add(new Employee(1, "Amit", "Engineering", 85000));
        employees.add(new Employee(2, "Priya", "Engineering", 95000));
        employees.add(new Employee(3, "Raj", "Marketing", 75000));
        employees.add(new Employee(4, "Sneha", "Sales", 65000));
        employees.add(new Employee(5, "Vikram", "Engineering", 110000));
        employees.add(new Employee(6, "Anjali", "HR", 70000));
        employees.add(new Employee(7, "Karan", "Finance", 90000));
        employees.add(new Employee(8, "Neha", "Engineering", 82000));
        employees.add(new Employee(9, "Rahul", "Marketing", 68000));
        employees.add(new Employee(10, "Pooja", "Engineering", 105000));
        employees.add(new Employee(11, "Deepak", "Sales", 60000));
        employees.add(new Employee(12, "Meera", "HR", 72000));
        employees.add(new Employee(13, "Arjun", "Engineering", 115000));
        employees.add(new Employee(14, "Shilpa", "Finance", 88000));
        employees.add(new Employee(15, "Sanjay", "Engineering", 78000));

        return employees;
    }
}