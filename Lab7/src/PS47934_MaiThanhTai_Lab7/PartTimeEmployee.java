package com.poly.lab7;

public class PartTimeEmployee extends Employee {

    private int workHours;
    private double salaryPerHour;

    public PartTimeEmployee(String id, String name,
                            int workHours, double salaryPerHour) {
        super(id, name);
        this.workHours = workHours;
        this.salaryPerHour = salaryPerHour;
    }

    @Override
    public double getSalary() {
        return workHours * salaryPerHour;
    }

    @Override
    public String toString() {
        return "PartTime | ID: " + id +
               ", Name: " + name +
               ", Salary: " + getSalary();
    }
}