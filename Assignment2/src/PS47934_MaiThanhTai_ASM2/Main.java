package com.poly.asm;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Scanner;

public class Main {

    static ArrayList<SanPham> list = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        int choice;

        do {
            System.out.println("\n========= MENU =========");
            System.out.println("1. Nhap san pham");
            System.out.println("2. Hien thi danh sach");
            System.out.println("3. Tim kiem theo ma");
            System.out.println("4. Xoa theo ma");
            System.out.println("5. Sap xep theo ten");
            System.out.println("6. Cap nhat theo ma");
            System.out.println("0. Thoat");
            System.out.print("Chon: ");

            choice = Integer.parseInt(sc.nextLine());

            switch (choice) {
                case 1 -> nhapSanPham();
                case 2 -> hienThi();
                case 3 -> timKiem();
                case 4 -> xoaSanPham();
                case 5 -> sapXep();
                case 6 -> capNhatSanPham();
                case 0 -> System.out.println("Thoat chuong trinh!");
                default -> System.out.println("Lua chon khong hop le!");
            }

        } while (choice != 0);
    }

    // ====== Nhập ======
    public static void nhapSanPham() {
        SanPham sp = new SanPham();
        sp.nhap(sc);
        list.add(sp);
        System.out.println("Da them san pham!");
    }

    // ====== Hiển thị ======
    public static void hienThi() {
        if (list.isEmpty()) {
            System.out.println("Danh sach rong!");
            return;
        }

        for (SanPham sp : list) {
            sp.xuat();
        }
    }

    // ====== Tìm kiếm ======
    public static void timKiem() {
        System.out.print("Nhap ma can tim: ");
        String ma = sc.nextLine();

        for (SanPham sp : list) {
            if (sp.getMaSP().equalsIgnoreCase(ma)) {
                sp.xuat();
                return;
            }
        }

        System.out.println("Khong tim thay!");
    }

    // ====== Xóa ======
    public static void xoaSanPham() {
        System.out.print("Nhap ma can xoa: ");
        String ma = sc.nextLine();

        for (int i = 0; i < list.size(); i++) {
            if (list.get(i).getMaSP().equalsIgnoreCase(ma)) {
                list.remove(i);
                System.out.println("Da xoa san pham!");
                return;
            }
        }

        System.out.println("Khong tim thay!");
    }

    // ====== Sắp xếp ======
    public static void sapXep() {
        Collections.sort(list, Comparator.comparing(SanPham::getTenSP));
        System.out.println("Da sap xep theo ten!");
    }

    // ====== Cập nhật ======
    public static void capNhatSanPham() {
        System.out.print("Nhap ma can cap nhat: ");
        String ma = sc.nextLine();

        for (SanPham sp : list) {
            if (sp.getMaSP().equalsIgnoreCase(ma)) {
                sp.capNhat(sc);
                System.out.println("Da cap nhat!");
                return;
            }
        }

        System.out.println("Khong tim thay!");
    }
}