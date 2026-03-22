import java.util.Scanner;

public class Lab2_Bai3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Nhap thang (1-12): ");
        int thang = sc.nextInt();

        switch (thang) {
            case 1:
            case 2:
            case 3:
                System.out.println("Mua xuan");
                break;
            case 4:
            case 5:
            case 6:
                System.out.println("Mua ha");
                break;
            case 7:
            case 8:
            case 9:
                System.out.println("Mua thu");
                break;
            case 10:
            case 11:
            case 12:
                System.out.println("Mua dong");
                break;
            default:
                System.out.println("Thang khong hop le");
        }
    }
}
