package com.poly.lab7;

import java.util.ArrayList;

public class Main {

    public static void main(String[] args) {

        // ===== Bài 2 =====
        ArrayList<Employee> employees = new ArrayList<>();

        employees.add(new FullTimeEmployee("E01", "An", 1000));
        employees.add(new PartTimeEmployee("E02", "Binh", 80, 10));

        System.out.println("=== DANH SÁCH NHÂN VIÊN ===");
        for (Employee e : employees) {
            System.out.println(e);
        }

        // ===== Bài 3 =====
        ArrayList<CashPayment> payments = new ArrayList<>();

        payments.add(new CashPayment());
        payments.add(new CashPayment());
        payments.add(new CashPayment());
        payments.add(new CashPayment());
        payments.add(new CashPayment());

        double amount = 1000;

        System.out.println("\n=== THANH TOÁN TIỀN MẶT ===");
        for (CashPayment p : payments) {
            double total = p.pay(amount);
            System.out.println("Số tiền cần thanh toán: " + total);
        }
    }
}