import java.util.Scanner;

public class No3Genap        {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Masukkan jam masuk (1-12): ");
        int jamMasuk = sc.nextInt();
        System.out.println("Masukkan jam keluar (1-12): ");
        int jamKeluar = sc.nextInt();

        int lamaParkirr;

        if (jamKeluar > jamMasuk) {
            lamaParkirr = jamKeluar - jamMasuk;
        } else {
            lamaParkirr = (12 - jamMasuk) + jamKeluar;
        }

        int biaya;

        if (lamaParkirr <= 2) {
            biaya = 1500;
        } else {
            biaya = 1500 + (lamaParkirr - 2) * 1000;
        }

        System.out.println("Lama Parkir: " + lamaParkirr + " Jam");
        System.out.println("Tarif Parkir: Rp " + biaya);
    }
}
