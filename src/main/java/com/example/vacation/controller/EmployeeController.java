package com.example.vacation.controller;

import com.example.vacation.dto.EmployeeResponse;
import com.example.vacation.dto.VacationRequest;
import com.example.vacation.dto.WorkRequest;
import com.example.vacation.model.EmployeeType;
import com.example.vacation.service.EmployeeService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/v1/employees")
public class EmployeeController {

    private final EmployeeService employeeService;

    public EmployeeController(EmployeeService employeeService) {
        this.employeeService = employeeService;
    }

    @GetMapping
    public ResponseEntity<List<EmployeeResponse>> getAllEmployees(
            @RequestParam(required = false) EmployeeType type) {
        if (type != null) {
            return ResponseEntity.ok(employeeService.getEmployeesByType(type));
        }
        return ResponseEntity.ok(employeeService.getAllEmployees());
    }

    @GetMapping("/{id}")
    public ResponseEntity<EmployeeResponse> getEmployeeById(@PathVariable String id) {
        return ResponseEntity.ok(employeeService.getEmployeeById(id));
    }

    @PostMapping("/{id}/work")
    public ResponseEntity<EmployeeResponse> recordWork(
            @PathVariable String id,
            @Valid @RequestBody WorkRequest request) {
        EmployeeResponse updated = employeeService.recordWork(id, request.daysWorked());
        return ResponseEntity.ok(updated);
    }

    @PostMapping("/{id}/vacation")
    public ResponseEntity<EmployeeResponse> recordVacation(
            @PathVariable String id,
            @Valid @RequestBody VacationRequest request) {
        EmployeeResponse updated = employeeService.recordVacation(id, request.days());
        return ResponseEntity.ok(updated);
    }
}
