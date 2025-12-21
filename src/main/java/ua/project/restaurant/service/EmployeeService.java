package ua.project.restaurant.service;

import ua.project.restaurant.model.Employee;

import java.util.ArrayList;
import java.util.List;

public class EmployeeService {

    private List<Employee> employees = new ArrayList<>();
    private int idCounter = 1;

    public void addEmployee(Employee employee) {
        employees.add(employee);
    }

    public void removeEmployee(int id) {
        employees.removeIf(e -> e.getId() == id);
    }

    public List<Employee> getAllEmployees() {
        return employees;
    }

    public int generateId() {
        return idCounter++;
    }
}
