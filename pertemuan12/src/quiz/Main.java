package quiz;

import java.util.Scanner;
import java.util.InputMismatchException;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Hewan hewan = null;

        System.out.println("=== PROGRAM SUARA HEWAN ===");
        System.out.println("1. Kucing");
        System.out.println("2. Anjing");

        try {
            System.out.print("Masukkan pilihan: ");
            int pilih = sc.nextInt();

            if (pilih == 1) {
                hewan = new Kucing();
                System.out.println("Hewan yang dipilih: Kucing");

            } else if (pilih == 2) {
                hewan = new Anjing();
                System.out.println("Hewan yang dipilih: Anjing");

            } else {
                System.out.println("Pilihan hewan tidak tersedia");
            }

            if (hewan != null) {
                System.out.println("Suara hewan:");
                hewan.suara();
            }

        } catch (InputMismatchException e) {
            System.out.println("Terjadi Kesalahan!");
            System.out.println("Input harus berupa angka");

        } finally {
            System.out.println("Program Selesai");
            sc.close();
        }
    }
}