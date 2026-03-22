package com.poly.asm;

import java.util.Scanner;

public class SanPhamDienMay extends SanPham {

    private int baoHanh;

    @Override
    public void nhap(Scanner sc) {
        super.nhap(sc);
        do {
            System.out.print("Nhap so thang bao hanh: ");
            baoHanh = Integer.parseInt(sc.nextLine());
            if (baoHanh < 0) {
                System.out.println("Bao hanh phai >= 0");
            }
        } while (baoHanh < 0);
    }

    @Override
    public void xuat() {
        super.xuat();
        System.out.println("Bao hanh: " + baoHanh + " thang");
    }

    @Override
    public double thanhTien() {
        return super.thanhTien() * 1.1; // +10% VAT
    }
}