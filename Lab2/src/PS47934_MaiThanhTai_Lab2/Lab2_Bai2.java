import java.util.Scanner;

public class Lab2_Bai2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Nhap diem Toan: ");
        double toan = sc.nextDouble();

        System.out.print("Nhap diem Ly: ");
        double ly = sc.nextDouble();

        System.out.print("Nhap diem Hoa: ");
        double hoa = sc.nextDouble();

        double dtb = (toan * 2 + ly + hoa) / 4;
        System.out.println("Diem trung binh: " + dtb);

        if (dtb >= 8) {
            System.out.println("Xep loai: Gioi");
        } else if (dtb >= 6.5) {
            System.out.println("Xep loai: Kha");
        } else if (dtb >= 5) {
            System.out.println("Xep loai: Trung binh");
        } else {
            System.out.println("Xep loai: Yeu");
        }
    }
}
