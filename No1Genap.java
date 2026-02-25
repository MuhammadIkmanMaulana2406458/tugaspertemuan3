import java.util.Scanner;

public class No1Genap {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Masukkan bilangan 1: ");
        int a = sc.nextInt();
        System.out.println("Masukkan bilangan 2: ");
        int b = sc.nextInt();
        System.out.println("Masukkan bilangan 3: ");
        int c = sc.nextInt();

        if (a % 1000 == 0) {
            System.out.println(a + " adalah ribuan");
        } else {
            System.out.println(a + " bukan ribuan");
        }

        if (b % 1000 == 0) {
            System.out.println(b + " adalah ribuan");
        } else {
            System.out.println(b + " bukan ribuan");
        }

        if (c % 1000 == 0) {
            System.out.println(c + " adalah ribuan");
        } else {
            System.out.println(c + " bukan ribuan");
        }
    }
}
