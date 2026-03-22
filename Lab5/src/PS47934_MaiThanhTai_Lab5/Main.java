package com.poly.lab5;

import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Laptop> list = new ArrayList<>();

        // Bài 2: Nhập và xuất 5 laptop
        System.out.println("--- Nhập 5 laptop ---");
        for (int i = 0; i < 5; i++) {
            System.out.println("Laptop thứ " + (i + 1) + ":");
            Laptop lp = new Laptop();
            lp.input();
            list.add(lp);
        }

        System.out.println("\n--- Danh sách laptop vừa nhập ---");
        for (Laptop lp : list) lp.output();

        // Bài 3: Xuất theo khoảng giá
        System.out.print("\nNhập giá min: "); double min = sc.nextDouble();
        System.out.print("Nhập giá max: "); double max = sc.nextDouble();
        sc.nextLine(); // Xóa bộ nhớ đệm
        System.out.println("--- Laptop trong khoảng giá ---");
        for (Laptop lp : list) {
            if (lp.getPrice() >= min && lp.getPrice() <= max) lp.output();
        }

        // Bài 4: Tìm theo ID hoặc Tên
        System.out.print("\nNhập ID hoặc Tên cần tìm: ");
        String keyword = sc.nextLine();
        for (Laptop lp : list) {
            if (lp.getId().equalsIgnoreCase(keyword) || lp.getName().contains(keyword)) {
                lp.output();
            }
        }

        // Bài 5: Cập nhật tên theo ID
        System.out.print("\nNhập ID cần cập nhật tên: ");
        String findId = sc.nextLine();
        for (Laptop lp : list) {
            if (lp.getId().equalsIgnoreCase(findId)) {
                System.out.print("Nhập tên mới: ");
                lp.setName(sc.nextLine());
                System.out.println("Cập nhật thành công!");
                break;
            }
        }

        // Bài 6: Sắp xếp theo tên (Sử dụng Comparator)
        Collections.sort(list, (a, b) -> a.getName().compareToIgnoreCase(b.getName()));
        System.out.println("\n--- Danh sách sau khi sắp xếp theo tên ---");
        for (Laptop lp : list) lp.output();
    }
}