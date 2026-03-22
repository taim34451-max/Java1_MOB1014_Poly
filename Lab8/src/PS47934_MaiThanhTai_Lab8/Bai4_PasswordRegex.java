package com.poly.lab8;

import java.util.Scanner;

public class Bai4_PasswordRegex {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Nhập mật khẩu: ");
        String password = sc.nextLine();

        String regex = "^(?=(.*[A-Z]){2,})(?=(.*[a-z]){2,})(?=(.*\\d){3,})(?=(.*[^a-zA-Z0-9]){1,}).{8,}$";

        if (password.matches(regex)) {
            System.out.println("Mật khẩu hợp lệ!");
        } else {
            System.out.println("Mật khẩu không hợp lệ!");
        }
    }
}