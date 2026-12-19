package quiz.quiz3;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        //array polymorphism
        Pengiriman[] layanan = {
            new Reguler(),
            new Express(),
            new ExpressPremium()
        };

        int pilihan;
        int jumlahTransaksi = 0;
        int totalPendapatan = 0;

        System.out.println("=== PROGRAM PENGIRIMAN BARANG ===");

        while (true) {

            System.out.println("\n1. Reguler");
            System.out.println("2. Express");
            System.out.println("3. Express Premium");
            System.out.println("0. Keluar");

            System.out.print("Pilih layanan : ");
            String inputPilihan = input.nextLine();

            //exception handling pilihan layanan
            try {
                pilihan = Integer.parseInt(inputPilihan);
            } catch (NumberFormatException e) {
                System.out.println("Pilihan harus berupa angka.");
                System.out.println("Transaksi gagal.");
                System.out.println("Proses transaksi selesai.");
                continue;
            }

            //keluar dan laporan akhir
            if (pilihan == 0) {
                System.out.println("\nJumlah transaksi berhasil : "
                        + jumlahTransaksi);
                System.out.println("Total pendapatan : Rp"
                        + totalPendapatan);
                System.out.println("Terima kasih. Program selesai.");
                break;
            }

            //Validasi pilihan layanan
            if (pilihan < 1 || pilihan > 3) {
                System.out.println("Pilihan layanan tidak tersedia.");
                System.out.println("Transaksi gagal.");
                System.out.println("Proses transaksi selesai.");
                continue;
            }

            System.out.print("Nama pelanggan : ");
            String nama = input.nextLine();

            System.out.print("Berat barang : ");
            String inputBerat = input.nextLine();

            int berat;

            //exception handling input berat
            try {
                berat = Integer.parseInt(inputBerat);
            } catch (NumberFormatException e) {
                System.out.println(
                    "Berat barang harus berupa bilangan bulat.");
                System.out.println("Transaksi gagal.");
                System.out.println("Proses transaksi selesai.");
                continue;
            }

            //validasi berat barang
            if (berat <= 0) {
                System.out.println(
                    "Berat barang harus lebih dari 0 kg.");
                System.out.println("Transaksi gagal.");
                System.out.println("Proses transaksi selesai.");
                continue;
            }

            if (berat > 50) {
                System.out.println(
                    "Berat barang tidak boleh lebih dari 50 kg.");
                System.out.println("Transaksi gagal.");
                System.out.println("Proses transaksi selesai.");
                continue;
            }

            //polymorphism
            Pengiriman pengiriman = layanan[pilihan - 1];

            int tarif = pengiriman.getTarifPerKg();
            int tambahan = pengiriman.getBiayaTambahan();
            int total = pengiriman.hitungBiaya(berat);

            //nampilin struk pengiriman
            System.out.println("\n===== STRUK PENGIRIMAN =====");
            System.out.println("Nama pelanggan : " + nama);
            System.out.println("Jenis layanan : "
                    + pengiriman.getNamaLayanan());
            System.out.println("Berat barang : " + berat + " kg");
            System.out.println("Tarif per kg : Rp" + tarif);
            System.out.println("Biaya tambahan : Rp" + tambahan);
            System.out.println("Total biaya : Rp" + total);
            System.out.println("Transaksi berhasil.");
            System.out.println("Proses transaksi selesai.");

            //nyimpan laporan transaksi
            jumlahTransaksi++;
            totalPendapatan += total;
        }

        input.close();
    }
}