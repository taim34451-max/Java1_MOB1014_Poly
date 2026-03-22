package com.poly.lab4; // Phải khớp với tên package trong Project của bạn

import java.util.Scanner;
import java.util.Locale;

public class Student {
    // Bài 4: Các thuộc tính để private
    private String id;
    private String name;
    private int age;
    private double gpa;

    // Bài 3: Hàm tạo không tham số (Bắt buộc để sv1 = new Student() hết lỗi)
    public Student() {
    }

    // Bài 3: Hàm tạo có đầy đủ tham số
    public Student(String id, String name, int age, double gpa) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.gpa = gpa;
    }

    // Bài 4: Getter và Setter (Để truy cập các thuộc tính private)
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public double getGpa() { return gpa; }
    public void setGpa(double gpa) { this.gpa = gpa; }

    // Bài 1: Phương thức nhập
    public void input() {
        Scanner sc = new Scanner(System.in).useLocale(Locale.US);
        System.out.print("Nhập ID: ");
        id = sc.nextLine();
        System.out.print("Nhập tên: ");
        name = sc.nextLine();
        System.out.print("Nhập tuổi: ");
        age = sc.nextInt();
        System.out.print("Nhập GPA: ");
        gpa = sc.nextDouble();
    }

    // Bài 1: Phương thức xếp loại
    public String rank() {
        if (gpa >= 9.0) return "Excellent";
        else if (gpa >= 8.0) return "Very Good";
        else if (gpa >= 6.5) return "Good";
        else if (gpa >= 5.0) return "Average";
        else return "Fail";
    }

    // Bài 1 & 2: Phương thức xuất
    public void output() {
        System.out.println("\n--- Thông tin sinh viên ---");
        System.out.println("ID: " + id);
        System.out.println("Tên: " + name);
        System.out.println("GPA: " + gpa);
        System.out.println("Xếp loại: " + rank());
    }
}