package com.poly.ifelsedemo.java;

import java.util.Scanner;

public class Lab1_Bai2 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Sửa thành không dấu
        System.out.print("Moi nhap ho va ten: ");
        String hoTen = scanner.nextLine();

        System.out.print("Moi nhap nam sinh: ");
        int namSinh = scanner.nextInt();

        int tuoi = 2026 - namSinh;

        System.out.println("-------------------------");
        // Sửa thành không dấu
        System.out.println("Ho ten: " + hoTen);
        System.out.println("Tuoi: " + tuoi);
    }
}