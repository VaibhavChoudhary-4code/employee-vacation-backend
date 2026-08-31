package com.example.vacation.service;

import com.example.vacation.dto.EmployeeResponse;
import com.example.vacation.model.Employee;
import com.example.vacation.model.EmployeeType;
import com.example.vacation.repository.EmployeeRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmployeeService {

    private final EmployeeRepository repository;

    public EmployeeService(EmployeeRepository repository) {
        this.repository = repository;
    }

    public List<EmployeeResponse> getAllEmployees() {
        return repository.findAll().stream()
                .map(EmployeeResponse::new)
                .toList();
    }

    public List<EmployeeResponse> getEmployeesByType(EmployeeType type) {
        return repository.findByType(type).stream()
                .map(EmployeeResponse::new)
                .toList();
    }

    public EmployeeResponse getEmployeeById(String id) {
        Employee employee = findEmployeeOrThrow(id);
        return new EmployeeResponse(employee);
    }

    public EmployeeResponse recordWork(String id, int daysWorked) {
        Employee employee = findEmployeeOrThrow(id);
        employee.work(daysWorked);
        return new EmployeeResponse(employee);
    }

    public EmployeeResponse recordVacation(String id, float days) {
        Employee employee = findEmployeeOrThrow(id);
        employee.takeVacation(days);
        return new EmployeeResponse(employee);
    }

    private Employee findEmployeeOrThrow(String id) {
        return repository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Employee not found with id: " + id));
    }
}
