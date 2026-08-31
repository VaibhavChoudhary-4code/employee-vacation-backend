package com.example.vacation.model;

public abstract class Employee {

    public static final int WORK_DAYS_PER_YEAR = 260;

    private final String id;
    private final String name;
    private final EmployeeType type;
    private int daysWorked;
    private float vacationDaysAccumulated;

    public Employee(String id, String name, EmployeeType type) {
        if (id == null || id.isBlank()) {
            throw new IllegalArgumentException("Employee ID cannot be null or blank");
        }
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Employee name cannot be null or blank");
        }
        this.id = id;
        this.name = name;
        this.type = type;
        this.daysWorked = 0;
        this.vacationDaysAccumulated = 0.0f;
    }

    public abstract float getAnnualVacationDays();

    public synchronized void work(int days) {
        if (days < 0 || days > WORK_DAYS_PER_YEAR) {
            throw new IllegalArgumentException("Days worked must be between 0 and " + WORK_DAYS_PER_YEAR + ". Provided: " + days);
        }
        if (this.daysWorked + days > WORK_DAYS_PER_YEAR) {
            throw new IllegalArgumentException("Cannot work more than " + WORK_DAYS_PER_YEAR + " days in a year. Current: " + this.daysWorked + ", Tried to add: " + days);
        }

        this.daysWorked += days;
        float accrued = days * (getAnnualVacationDays() / (float) WORK_DAYS_PER_YEAR);
        this.vacationDaysAccumulated += accrued;
    }

    public synchronized void takeVacation(float days) {
        if (days < 0) {
            throw new IllegalArgumentException("Vacation days cannot be negative: " + days);
        }
        if (days > this.vacationDaysAccumulated) {
            throw new IllegalArgumentException(
                String.format("Insufficient vacation days. Requested: %.2f, Available: %.2f", days, this.vacationDaysAccumulated)
            );
        }

        this.vacationDaysAccumulated -= days;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public EmployeeType getType() {
        return type;
    }

    public int getDaysWorked() {
        return daysWorked;
    }

    public float getVacationDaysAccumulated() {
        return vacationDaysAccumulated;
    }
}
