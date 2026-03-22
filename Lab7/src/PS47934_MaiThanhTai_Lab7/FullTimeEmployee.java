package com.poly.lab7;

public class FullTimeEmployee extends Employee {

    private double basicSalary;

    public FullTimeEmployee(String id, String name, double basicSalary) {
        super(id, name);
        this.basicSalary = basicSalary;
    }

    @Override
    public double getSalary() {
        return basicSalary;
    }

    @Override
    public String toString() {
        return "FullTime | ID: " + id +
               ", Name: " + name +
               ", Salary: " + getSalary();
    }
}