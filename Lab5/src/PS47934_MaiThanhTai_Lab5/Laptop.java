package com.poly.lab5;


import java.util.Scanner;

public class Laptop {
    private String id;
    private String name;
    private String type;
    private double price;
    private int quantity;

    // Hàm tạo (Constructor) không tham số
    public Laptop() {}

    // Hàm tạo có tham số
    public Laptop(String id, String name, String type, double price, int quantity) {
        this.id = id;
        this.name = name;
        this.type = type;
        this.price = price;
        this.quantity = quantity;
    }

    // Getter và Setter
    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public double getPrice() { return price; }

    // Phương thức nhập dữ liệu
    public void input() {
        Scanner s = new Scanner(System.in);
        System.out.print("Nhập ID: "); id = s.nextLine();
        System.out.print("Nhập tên: "); name = s.nextLine();
        System.out.print("Nhập loại: "); type = s.nextLine();
        System.out.print("Nhập giá: "); price = Double.parseDouble(s.nextLine());
        System.out.print("Nhập số lượng: "); quantity = Integer.parseInt(s.nextLine());
    }

    // Phương thức xuất dữ liệu
    public void output() {
        System.out.printf("ID: %s | Tên: %s | Loại: %s | Giá: %.2f | SL: %d\n", 
                          id, name, type, price, quantity);
    }
}