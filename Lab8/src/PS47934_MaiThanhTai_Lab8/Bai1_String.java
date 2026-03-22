package com.poly.lab8;

import java.util.Scanner;

public class Bai1_String {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Nhập họ tên sinh viên: ");
        String name = sc.nextLine();

        // Xóa khoảng trắng đầu/cuối
        name = name.trim();

        // Chuyển sang chữ in hoa
        String upperName = name.toUpperCase();

        // Đếm ký tự (không tính khoảng trắng đầu/cuối)
        int length = name.length();

        System.out.println("Tên sau xử lý: " + upperName);
        System.out.println("Số ký tự: " + length);
    }
}