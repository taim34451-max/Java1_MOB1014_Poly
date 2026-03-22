package com.poly.asmgiaidoan1;

import java.util.Scanner;

public class SanPham {

    String maSP;
    String tenSP;
    double donGia;
    int soLuong;

    // Constructor mặc định
    public SanPham() {
    }

    // Constructor đầy đủ
    public SanPham(String maSP, String tenSP, double donGia, int soLuong) {
        this.maSP = maSP;
        this.tenSP = tenSP;
        this.donGia = donGia;
        this.soLuong = soLuong;
    }

    public void Nhap() {
        Scanner sc = new Scanner(System.in);

        System.out.print("Nhap ma san pham: ");
        maSP = sc.nextLine();

        System.out.print("Nhap ten san pham: ");
        tenSP = sc.nextLine();

        System.out.print("Nhap don gia: ");
        donGia = Double.parseDouble(sc.nextLine());

        System.out.print("Nhap so luong: ");
        soLuong = Integer.parseInt(sc.nextLine());
    }

    public double thanhTien() {
        return donGia * soLuong;
    }

    public void Xuat() {
        System.out.println("----- THONG TIN SAN PHAM -----");
        System.out.println("Ma SP: " + maSP);
        System.out.println("Ten SP: " + tenSP);
        System.out.println("Don gia: " + donGia);
        System.out.println("So luong: " + soLuong);
        System.out.println("Thanh tien: " + thanhTien());
    }

    public void capNhat() {
        Scanner sc = new Scanner(System.in);

        System.out.print("Nhap ten moi: ");
        tenSP = sc.nextLine();

        System.out.print("Nhap don gia moi: ");
        donGia = Double.parseDouble(sc.nextLine());

        System.out.print("Nhap so luong moi: ");
        soLuong = Integer.parseInt(sc.nextLine());
    }
}
