package com.poly.asm;

import java.util.Scanner;

public class SanPham {

    private String maSP;
    private String tenSP;
    private double donGia;
    private int soLuong;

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

    // ======= NHẬP (Giai đoạn 2 có kiểm tra mã) =======
    public void nhap(Scanner sc) {

        // Kiểm tra mã SPXXX
        do {
            System.out.print("Nhap ma san pham (SPXXX): ");
            maSP = sc.nextLine();
            if (!maSP.matches("^SP\\d{3}$")) {
                System.out.println("Sai dinh dang! VD: SP001");
            }
        } while (!maSP.matches("^SP\\d{3}$"));

        System.out.print("Nhap ten san pham: ");
        tenSP = sc.nextLine();

        System.out.print("Nhap don gia: ");
        donGia = Double.parseDouble(sc.nextLine());

        System.out.print("Nhap so luong: ");
        soLuong = Integer.parseInt(sc.nextLine());
    }

    // ======= THÀNH TIỀN =======
    public double thanhTien() {
        return donGia * soLuong;
    }

    // ======= XUẤT =======
    public void xuat() {
        System.out.println("----- THONG TIN SAN PHAM -----");
        System.out.println("Ma SP: " + maSP);
        System.out.println("Ten SP: " + tenSP);
        System.out.printf("Don gia: %,.0f VND\n", donGia);
        System.out.println("So luong: " + soLuong);
        System.out.printf("Thanh tien: %,.0f VND\n", thanhTien());
    }

    // ======= CẬP NHẬT =======
    public void capNhat(Scanner sc) {

        System.out.print("Nhap ten moi: ");
        tenSP = sc.nextLine();

        System.out.print("Nhap don gia moi: ");
        donGia = Double.parseDouble(sc.nextLine());

        System.out.print("Nhap so luong moi: ");
        soLuong = Integer.parseInt(sc.nextLine());
    }

    // ======= GETTER =======
    public String getMaSP() {
        return maSP;
    }

    public String getTenSP() {
        return tenSP;
    }
}