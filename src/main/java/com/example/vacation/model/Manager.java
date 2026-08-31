package com.example.vacation.model;

public class Manager extends SalariedEmployee {

    public static final float MANAGER_ANNUAL_VACATION_DAYS = 30.0f;

    public Manager(String id, String name) {
        super(id, name, EmployeeType.MANAGER);
    }

    @Override
    public float getAnnualVacationDays() {
        return MANAGER_ANNUAL_VACATION_DAYS;
    }
}
