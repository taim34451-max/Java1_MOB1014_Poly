package com.poly.qlsinhvien;

import java.util.Scanner;

public class Student {
    private String email;
    private String name;
    private double mark;

    // Constructor rỗng
    public Student() {
    }

    // Getter & Setter
    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getMark() {
        return mark;
    }

    public void setMark(double mark) {
        this.mark = mark;
    }

    // Xếp loại
    public String getGrade() {
        if (mark < 5) {
            return "ROT";
        } else if (mark > 9) {
            return "GIOI";
        } else {
            return "DAU";
        }
    }

    // Nhập thông tin
   public void input(Scanner sc) {
    System.out.print("Nhap email: ");
    email = sc.nextLine();

    System.out.print("Nhap ten: ");
    name = sc.nextLine();

    System.out.print("Nhap diem: ");
    mark = Double.parseDouble(sc.nextLine());
}

    // Xuất thông tin
    public void output() {
        System.out.println("Email: " + email);
        System.out.println("Ten: " + name);
        System.out.println("Diem: " + mark);
        System.out.println("Xep loai: " + getGrade());
        System.out.println("---------------------");
    }
}