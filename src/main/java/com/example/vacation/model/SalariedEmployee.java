package com.example.vacation.model;

public class SalariedEmployee extends Employee {

    public static final float ANNUAL_VACATION_DAYS = 15.0f;

    public SalariedEmployee(String id, String name) {
        super(id, name, EmployeeType.SALARIED);
    }

    protected SalariedEmployee(String id, String name, EmployeeType type) {
        super(id, name, type);
    }

    @Override
    public float getAnnualVacationDays() {
        return ANNUAL_VACATION_DAYS;
    }
}
