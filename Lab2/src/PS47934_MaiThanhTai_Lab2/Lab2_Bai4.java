import java.util.Scanner;

public class Lab2_Bai4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Nhap so a: ");
        double a = sc.nextDouble();

        System.out.print("Nhap so b: ");
        double b = sc.nextDouble();

        System.out.print("Nhap phep toan (+, -, *, /): ");
        char pt = sc.next().charAt(0);

        switch (pt) {
            case '+':
                System.out.println("Ket qua: " + (a + b));
                break;
            case '-':
                System.out.println("Ket qua: " + (a - b));
                break;
            case '*':
                System.out.println("Ket qua: " + (a * b));
                break;
            case '/':
                if (b != 0) {
                    System.out.println("Ket qua: " + (a / b));
                } else {
                    System.out.println("Khong chia duoc cho 0");
                }
                break;
            default:
                System.out.println("Phep toan khong hop le");
        }
    }
}
