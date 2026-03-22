package com.poly.ifelsedemo.java;

import java.util.Scanner;

public class Lab1_Bai4 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Yeu cau de bai: Khai bao PI la hang so
        // Tu khoa 'final' nghia la bien nay khong the bi thay doi gia tri ve sau
        final double PI = 3.14; 

        System.out.println("=== TINH HINH CHU NHAT ===");

        // 1. Nhap chieu dai va chieu rong
        System.out.print("Moi nhap chieu dai: ");
        double dai = scanner.nextDouble();

        System.out.print("Moi nhap chieu rong: ");
        double rong = scanner.nextDouble();

        // 2. Tinh toan
        // Chu vi = (dai + rong) * 2
        double chuVi = (dai + rong) * 2;
        
        // Dien tich = dai * rong
        double dienTich = dai * rong;

        // 3. Xuat ket qua
        System.out.println("-------------------------");
        System.out.println("Chieu dai: " + dai);
        System.out.println("Chieu rong: " + rong);
        System.out.println("Chu vi: " + chuVi);
        System.out.println("Dien tich: " + dienTich);
        
        // In thu PI ra de chung minh minh co lam theo yeu cau
        System.out.println("Hang so PI (Demo): " + PI);
    }
}