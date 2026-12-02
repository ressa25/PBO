import java.util.Scanner;

public class NamaHari {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan kode hari (0-6): ");
        int kode = input.nextInt();

        String hari;

        if (kode == 0) {
            hari = "Minggu";
        } else if (kode == 1) {
            hari = "Senin";
        } else if (kode == 2) {
            hari = "Selasa";
        } else if (kode == 3) {
            hari = "Rabu";
        } else if (kode == 4) {
            hari = "Kamis";
        } else if (kode == 5) {
            hari = "Jumat";
        } else if (kode == 6) {
            hari = "Sabtu";
        } else {
            hari = "Kode tidak valid (harus 0-6)";
        }

        System.out.println("Hari: " + hari);

        input.close();
    }
}