package quiz;

import java.util.Scanner;

public class datahewan {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.println("=== PROGRAM INFORMASI HEWAN ===");
        System.out.println("1. Sotong");
        System.out.println("2. Platipus");
        System.out.println("3. Sigung");

        System.out.print("Pilih jenis hewan: ");
        int pilihan = input.nextInt();
        input.nextLine();

        System.out.print("Masukkan nama hewan: ");
        String nama = input.nextLine();

        System.out.print("Masukkan habitat: ");
        String habitat = input.nextLine();

        System.out.print("Masukkan umur: ");
        int umur = input.nextInt();
        input.nextLine();

        hewan hewan = null;

        switch (pilihan) {

            case 1:
                System.out.print("Masukkan kemampuan menyamar: ");
                String kemampuan = input.nextLine();

                hewan = new hewanmenyamar(
                    nama, habitat, umur, kemampuan
                );
                break;

            case 2:
                System.out.print("Masukkan jenis racun: ");
                String racun = input.nextLine();

                hewan = new hewanberacun(
                    nama, habitat, umur, racun
                );
                break;

            case 3:
                System.out.print("Masukkan cairan pertahanan: ");
                String cairan = input.nextLine();

                hewan = new hewanpertahananbau(
                    nama, habitat, umur, cairan
                );
                break;

            default:
                System.out.println("Pilihan tidak tersedia!");
                input.close();
                return;
        }

        System.out.println("\n=== HASIL DATA HEWAN ===");
        hewan.info();
        hewan.bertahanHidup();

        input.close();
    }
}