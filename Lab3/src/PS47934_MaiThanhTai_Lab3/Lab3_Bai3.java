import java.util.Scanner;
import java.util.Arrays;

public class Lab3_Bai3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Nhap so phan tu n: ");
        int n = sc.nextInt();

        int[] a = new int[n];

        // Nhap mang
        for (int i = 0; i < n; i++) {
            System.out.print("a[" + i + "] = ");
            a[i] = sc.nextInt();
        }

        // Xuat mang
        System.out.println("Mang vua nhap:");
        for (int i = 0; i < n; i++) {
            System.out.print(a[i] + " ");
        }
        System.out.println();

        // Cac so chan
        System.out.println("Cac so chan trong mang:");
        for (int i = 0; i < n; i++) {
            if (a[i] % 2 == 0) {
                System.out.print(a[i] + " ");
            }
        }
        System.out.println();

        // Tong chia het cho 4
        int tong = 0;
        for (int i = 0; i < n; i++) {
            if (a[i] % 4 == 0) {
                tong += a[i];
            }
        }
        System.out.println("Tong cac so chia het cho 4: " + tong);

        // Tim vi tri x
        System.out.print("Nhap gia tri x can tim: ");
        int x = sc.nextInt();
        boolean found = false;

        for (int i = 0; i < n; i++) {
            if (a[i] == x) {
                System.out.println("x xuat hien tai vi tri: " + i);
                found = true;
            }
        }

        if (!found) {
            System.out.println("Khong tim thay");
        }

        // Sap xep giam dan
        Arrays.sort(a);
        System.out.println("Mang giam dan:");
        for (int i = n - 1; i >= 0; i--) {
            System.out.print(a[i] + " ");
        }
        System.out.println();

        // Gia tri lon nhat
        int max = a[n - 1];
        System.out.println("Gia tri lon nhat: " + max);
    }
}
