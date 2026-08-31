package com.example.vacation.repository;

import com.example.vacation.model.Employee;
import com.example.vacation.model.EmployeeType;
import com.example.vacation.model.HourlyEmployee;
import com.example.vacation.model.Manager;
import com.example.vacation.model.SalariedEmployee;
import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

@Repository
public class EmployeeRepository {

    private final Map<String, Employee> employeeStore = new ConcurrentHashMap<>();

    @PostConstruct
    public void init() {
        for (int i = 1; i <= 10; i++) {
            employeeStore.put("H-" + i, new HourlyEmployee("H-" + i, "Hourly Employee " + i));
            employeeStore.put("S-" + i, new SalariedEmployee("S-" + i, "Salaried Employee " + i));
            employeeStore.put("M-" + i, new Manager("M-" + i, "Manager " + i));
        }
    }

    public List<Employee> findAll() {
        return new ArrayList<>(employeeStore.values());
    }

    public List<Employee> findByType(EmployeeType type) {
        return employeeStore.values().stream()
                .filter(emp -> emp.getType() == type)
                .toList();
    }

    public Optional<Employee> findById(String id) {
        return Optional.ofNullable(employeeStore.get(id));
    }
}
