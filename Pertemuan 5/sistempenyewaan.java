package penyewaan;

import java.util.Scanner;

public class sistempenyewaan {

    static Scanner input = new Scanner(System.in);

    // Mengubah angka menjadi format rupiah
    static String rupiah(double nilai) {
        return "Rp" + String.format("%,.0f", nilai).replace(",", ".");
    }

    // Menampilkan bukti penyewaan
    static void cetakBukti(penyewaan sewa) {
        System.out.println("\n====== BUKTI PENYEWAAN ======");
        System.out.println("Nama penyewa         : " + sewa.getNama());
        System.out.println("jenis kamera         : " + sewa.getJenisKamera());
        System.out.println("Harga per hari       : " + rupiah(sewa.getHarga()));
        System.out.println("Lama sewa            : " + sewa.getHari() + " hari");
        System.out.println("Total sebelum diskon : " + rupiah(sewa.getsubTotal()));
        System.out.println("Diskon               : " + rupiah(sewa.getDiskon()));
        System.out.println("Total pembayaran     : " + rupiah(sewa.getTotal()));
        System.out.println("=============================");

        if (sewa.getDiskon() > 0) {
            System.out.println("Selamat! Anda mendapatkan diskon 10%.");
        }
    }

    // Proses penyewaan kamera
    static void mulaiPenyewaan() {

        System.out.print("\nMasukkan nama penyewa: ");
        String nama = input.nextLine();

        menu.tampilkanMenuKamera();

        System.out.print("Pilih kamera (1/2): ");
        int pilihan = input.nextInt();

        if (pilihan != 1 && pilihan != 2) {
            System.out.println("Pilihan kamera tidak valid!");
            return;
        }

        System.out.print("Lama sewa (hari): ");
        int hari = input.nextInt();

        if (hari <= 0) {
            System.out.println("Lama sewa harus lebih dari 0 hari!");
            return;
        }

        // Membuat objek berdasarkan pilihan kamera
        penyewaan sewa;

        switch (pilihan) {
            case 1:
                sewa = new DSLR(nama, hari);
                break;

            case 2:
                sewa = new mirrorless(nama, hari);
                break;

            default:
                return;
        }

        // Menampilkan bukti penyewaan
        cetakBukti(sewa);

        // Memory Management
        // Melepaskan reference objek setelah selesai digunakan
        sewa = null;
    }

    // Method utama
    public static void main(String[] args) {

        int pilihan;

        System.out.println("====== PENYEWAAN KAMERA ======");

        // Langsung mulai penyewaan pertama
        mulaiPenyewaan();

        do {
            menu.tampilkanMenu();

            pilihan = input.nextInt();
            input.nextLine();

            switch (pilihan) {
                case 1:
                    mulaiPenyewaan();
                    break;

                case 2:
                    System.out.println(
                        "\nTerima kasih telah menggunakan "
                        + "Layanan Sewa Kamera."
                    );
                    System.out.println("Sampai jumpa!");
                    break;

                default:
                    System.out.println("Pilihan menu tidak valid!");
            }

        } while (pilihan != 2);

        input.close();
    }
}