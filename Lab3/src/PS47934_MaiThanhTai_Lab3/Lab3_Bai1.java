import java.util.Scanner;

public class Lab3_Bai1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n;
        do {
            System.out.print("Nhap so nguyen duong n: ");
            n = sc.nextInt();
        } while (n <= 0);

        int tong = 0;
        int dem = 0;

        for (int i = 1; i <= n; i++) {
            if (i % 3 == 0) {
                tong += i;
                dem++;
            }
        }

        if (dem > 0) {
            double tb = (double) tong / dem;
            System.out.println("Trung binh cac so chia het cho 3: " + tb);
        } else {
            System.out.println("Khong co so nao chia het cho 3");
        }
    }
}
