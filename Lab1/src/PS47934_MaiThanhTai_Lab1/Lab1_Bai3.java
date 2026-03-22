package com.poly.ifelsedemo.java;

import java.util.Scanner;

public class Lab1_Bai3 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        System.out.println("=== TINH CHU VI VA DIEN TICH HINH TRON ===");
        
        // 1. Nhập bán kính
        System.out.print("Moi nhap ban kinh R: ");
        double r = scanner.nextDouble();
        
        // 2. Tính toán
        // Math.PI là số Pi có sẵn trong Java (3.14159...)
        // Math.pow(r, 2) là r mũ 2
        double chuVi = 2 * Math.PI * r;
        double dienTich = Math.PI * Math.pow(r, 2);
        
        // 3. Xuất kết quả
        System.out.println("-------------------------");
        System.out.println("Ban kinh: " + r);
        System.out.println("Chu vi: " + chuVi);
        System.out.println("Dien tich: " + dienTich);
    }
}