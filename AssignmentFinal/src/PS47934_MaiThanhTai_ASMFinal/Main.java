package com.poly.asm;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    static ArrayList<SanPham> list = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        int choice;

        do {
            System.out.println("\n===== ASM FINAL =====");
            System.out.println("1. Them San Pham Dien May");
            System.out.println("2. Them San Pham Thuc Pham");
            System.out.println("3. Hien thi tat ca");
            System.out.println("0. Thoat");
            System.out.print("Chon: ");

            choice = Integer.parseInt(sc.nextLine());

            switch (choice) {
                case 1 -> {
                    SanPham sp = new SanPhamDienMay();
                    sp.nhap(sc);
                    list.add(sp);
                    System.out.println("Da them Dien May!");
                }

                case 2 -> {
                    SanPham sp = new SanPhamThucPham();
                    sp.nhap(sc);
                    list.add(sp);
                    System.out.println("Da them Thuc Pham!");
                }

                case 3 -> {
                    if (list.isEmpty()) {
                        System.out.println("Danh sach rong!");
                    } else {
                        for (SanPham sp : list) {
                            System.out.println("-------------------------");
                            sp.xuat(); // ĐA HÌNH xảy ra ở đây
                        }
                    }
                }

                case 0 -> System.out.println("Thoat chuong trinh!");
                default -> System.out.println("Lua chon khong hop le!");
            }

        } while (choice != 0);
    }
}