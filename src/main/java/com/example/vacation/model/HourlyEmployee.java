package com.example.vacation.model;

public class HourlyEmployee extends Employee {

    public static final float ANNUAL_VACATION_DAYS = 10.0f;

    public HourlyEmployee(String id, String name) {
        super(id, name, EmployeeType.HOURLY);
    }

    @Override
    public float getAnnualVacationDays() {
        return ANNUAL_VACATION_DAYS;
    }
}
