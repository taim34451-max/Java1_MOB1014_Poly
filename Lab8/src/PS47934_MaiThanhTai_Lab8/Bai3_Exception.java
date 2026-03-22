package com.poly.lab8;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Bai3_Exception {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int age = -1;

        try {
            while (true) {
                try {
                    System.out.print("Nhập tuổi: ");
                    age = sc.nextInt();

                    if (age <= 0) {
                        throw new Exception("Tuổi phải > 0");
                    }

                    break; // hợp lệ thì thoát vòng lặp

                } catch (InputMismatchException e) {
                    System.out.println("Phải nhập số nguyên!");
                    sc.nextLine(); // clear buffer
                } catch (Exception e) {
                    System.out.println(e.getMessage());
                }
            }

            System.out.println("Tuổi hợp lệ: " + age);

        } finally {
            System.out.println("Kết thúc quá trình nhập dữ liệu");
        }
    }
}