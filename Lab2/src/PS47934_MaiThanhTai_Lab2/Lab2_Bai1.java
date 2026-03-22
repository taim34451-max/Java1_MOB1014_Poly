import java.util.Scanner;

public class Lab2_Bai1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Nhap so nguyen: ");
        int n = sc.nextInt();

        // Kiem tra chan le
        if (n % 2 == 0) {
            System.out.println("So chan");
        } else {
            System.out.println("So le");
        }

        // Kiem tra am duong
        if (n > 0) {
            System.out.println("So nguyen duong");
        } else if (n < 0) {
            System.out.println("So nguyen am");
        } else {
            System.out.println("So 0");
        }
    }
}
