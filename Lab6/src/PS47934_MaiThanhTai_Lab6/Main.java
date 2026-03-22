package com.poly.lab6;

import java.util.ArrayList;

public class Main {

    public static void main(String[] args) {

        ArrayList<Cylinder> list = new ArrayList<>();

        // Tạo dữ liệu mẫu
        list.add(new Cylinder(3, "Red", 5));
        list.add(new Cylinder(2.5, "Blue", 4));
        list.add(new Cylinder(4, "Green", 6));

        // Duyệt danh sách
        System.out.println("=== Danh sách hình trụ ===");
        for (Cylinder c : list) {
            System.out.println(c);
        }

        // Tính tổng thể tích
        double totalVolume = 0;
        for (Cylinder c : list) {
            totalVolume += c.getVolume();
        }

        System.out.println("\nTổng thể tích: " + totalVolume);

        // Tìm hình trụ có thể tích lớn nhất
        Cylinder max = list.get(0);
        for (Cylinder c : list) {
            if (c.getVolume() > max.getVolume()) {
                max = c;
            }
        }

        System.out.println("\nHình trụ có thể tích lớn nhất:");
        System.out.println(max);
    }
}