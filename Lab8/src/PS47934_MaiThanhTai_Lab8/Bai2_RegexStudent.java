package com.poly.lab8;

import java.util.Scanner;

public class Bai2_RegexStudent {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Nhập ID (SVxxx): ");
        String id = sc.nextLine();

        System.out.print("Nhập Họ tên: ");
        String name = sc.nextLine();

        System.out.print("Nhập SĐT: ");
        String phone = sc.nextLine();

        System.out.print("Nhập Email: ");
        String email = sc.nextLine();

        boolean valid = true;

        // Regex kiểm tra
        if (!id.matches("SV\\d{3}")) {
            System.out.println("ID không hợp lệ!");
            valid = false;
        }

        if (!name.matches("[a-zA-Z\\s]+")) {
            System.out.println("Tên không hợp lệ!");
            valid = false;
        }

        if (!phone.matches("0\\d{9}")) {
            System.out.println("SĐT không hợp lệ!");
            valid = false;
        }

        if (!email.matches("^[\\w.-]+@[\\w.-]+\\.[a-zA-Z]{2,6}$")) {
            System.out.println("Email không hợp lệ!");
            valid = false;
        }

        if (valid) {
            System.out.println("Dữ liệu hợp lệ!");
        }
    }
}