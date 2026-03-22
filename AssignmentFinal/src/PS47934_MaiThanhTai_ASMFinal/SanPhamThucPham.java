package com.poly.asm;

import java.util.Scanner;

public class SanPhamThucPham extends SanPham {

    private String hanSuDung;

    @Override
    public void nhap(Scanner sc) {
        super.nhap(sc);
        System.out.print("Nhap han su dung: ");
        hanSuDung = sc.nextLine();
    }

    @Override
    public void xuat() {
        super.xuat();
        System.out.println("Han su dung: " + hanSuDung);
    }

    @Override
    public double thanhTien() {
        return super.thanhTien() * 0.95; // giảm 5%
    }
}