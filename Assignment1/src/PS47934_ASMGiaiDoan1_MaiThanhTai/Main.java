package com.poly.asmgiaidoan1;



public class Main {
    public static void main(String[] args) {
         System.setProperty("file.encoding", "UTF-8");

        SanPham sp = new SanPham();

        sp.Nhap();
        sp.Xuat();

        System.out.println("\n--- Cap nhat ---");
        sp.capNhat();
        sp.Xuat();
    }
}