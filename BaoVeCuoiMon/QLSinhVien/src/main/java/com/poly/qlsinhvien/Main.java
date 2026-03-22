package com.poly.qlsinhvien;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    static Scanner sc = new Scanner(System.in);
    static ArrayList<Student> list = new ArrayList<>();

    public static void main(String[] args) {
        int choice;

        do {
            System.out.println("\n===== MENU =====");
            System.out.println("1. Nhap danh sach");
            System.out.println("2. Xoa theo email");
            System.out.println("3. Hien thi danh sach");
            System.out.println("4. Tim theo khoang diem");
            System.out.println("5. Sap xep theo diem giam dan");
            System.out.println("0. Thoat");

            System.out.print("Chon: ");
            choice = Integer.parseInt(sc.nextLine());

            switch (choice) {
                case 1 -> nhapDanhSach();
                case 2 -> xoaTheoEmail();
                case 3 -> hienThi();
                case 4 -> timTheoKhoangDiem();
                case 5 -> sapXepTheoDiem();
                case 0 -> System.out.println("Thoat!");
                default -> System.out.println("Chon sai!");
            }

        } while (choice != 0);
    }

    static void nhapDanhSach() {
        System.out.print("Nhap so luong: ");
        int n = Integer.parseInt(sc.nextLine());

        for (int i = 0; i < n; i++) {
            System.out.println("Sinh vien thu " + (i + 1));
            Student sv = new Student();
            sv.input(sc);
            list.add(sv);
        }
    }

   static void xoaTheoEmail() {
    System.out.print("Nhap email: ");
    String email = sc.nextLine();

    boolean removed = list.removeIf(sv -> 
            sv.getEmail().equalsIgnoreCase(email));

    if (removed) {
        System.out.println("Da xoa sinh vien!");
    } else {
        System.out.println("Khong tim thay email!");
    }
}

    static void hienThi() {
        for (Student sv : list) {
            sv.output();
        }
    }

    static void timTheoKhoangDiem() {
        System.out.print("Min: ");
        double min = Double.parseDouble(sc.nextLine());

        System.out.print("Max: ");
        double max = Double.parseDouble(sc.nextLine());

        for (Student sv : list) {
            if (sv.getMark() >= min && sv.getMark() <= max) {
                sv.output();
            }
        }
    }

    static void sapXepTheoDiem() {
        list.sort((a, b) -> Double.compare(b.getMark(), a.getMark()));
        hienThi();
    }
}