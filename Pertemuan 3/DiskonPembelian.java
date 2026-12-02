import java.util.Scanner;

public class DiskonPembelian {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan jumlah pembelian (Rp): ");
        double pembelian = input.nextDouble();

        double persenDiskon;

        if (pembelian >= 1000000) {
            persenDiskon = 20;
        } else if (pembelian >= 500000) {
            persenDiskon = 10;
        } else if (pembelian >= 100000) {
            persenDiskon = 5;
        } else {
            persenDiskon = 0;
        }

        double diskon = pembelian * persenDiskon / 100;
        double totalBayar = pembelian - diskon;

        System.out.println("\n--- RINCIAN PEMBELIAN ---");
        System.out.println("Jumlah pembelian : Rp " + pembelian);
        System.out.println("Diskon (" + persenDiskon + "%)  : Rp " + diskon);
        System.out.println("Total bayar      : Rp " + totalBayar);

        input.close();
    }
}