import java.util.Scanner;

public class Lab3_Bai2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n;

        do {
            System.out.print("Nhap so chia het cho 3 va 5: ");
            n = sc.nextInt();
        } while (n % 3 != 0 || n % 5 != 0);

        System.out.println("So hop le: " + n);
    }
}
