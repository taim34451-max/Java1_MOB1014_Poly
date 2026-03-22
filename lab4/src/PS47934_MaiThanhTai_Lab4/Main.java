package com.poly.lab4;
public class Main {
    public static void main(String[] args) {
        // Bài 2 & 5: Tạo sinh viên 1 dùng hàm tạo không tham số và nhập từ bàn phím
        System.out.println("NHẬP SINH VIÊN 1:");
        Student sv1 = new Student();
        sv1.input();

        // Bài 3 & 5: Tạo sinh viên 2 dùng hàm tạo có tham số (Khởi tạo nhanh)
        System.out.println("\nKHỞI TẠO SINH VIÊN 2 (Mặc định):");
        Student sv2 = new Student("PS47934", "Mai Thanh Tài", 19, 9.5);

        // Xuất kết quả
        System.out.println("\nKẾT QUẢ CUỐI CÙNG:");
        sv1.output();
        sv2.output();
    }
}