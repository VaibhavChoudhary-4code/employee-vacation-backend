package com.example.vacation.dto;

import com.example.vacation.model.Employee;
import com.example.vacation.model.EmployeeType;

public record EmployeeResponse(
    String id,
    String name,
    EmployeeType type,
    int daysWorked,
    float vacationDaysAccumulated
) {
    public EmployeeResponse(Employee employee) {
        this(
            employee.getId(),
            employee.getName(),
            employee.getType(),
            employee.getDaysWorked(),
            employee.getVacationDaysAccumulated()
        );
    }
}
