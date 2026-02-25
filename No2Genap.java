import java.util.Scanner;

public class No2Genap {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Masukkan angka 1: ");
        int a = sc.nextInt();
        System.out.println("Masukkan angka 2: ");
        int b = sc.nextInt();
        System.out.println("Masukkan angka 3: ");
        int c = sc.nextInt();

        if (a >= b && a >= c) {
            System.out.println("Nilai terbesar: " + a);
        } else if (b >= a && b >= c) {
            System.out.println("Nilai terbesar: " + b);
        } else {
            System.out.println("Nilai terbesar: " + c);
        }
    }
}
