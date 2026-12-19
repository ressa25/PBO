package quiz.quiz2;

import java.util.Scanner;
import java.util.InputMismatchException;

public class Main {

    public static void main(String[] args){

        Scanner input = new Scanner(System.in);
        Kendaraan kendaraan = null;

        int pilihan;
        int jam;
        int biaya;

        System.out.println("=====PROGRAM PARKIR KENDARAAN=====");

        while (true) {

            try {

                System.out.println("\nPilih Jenis Kendaraan:");
                System.out.println("1. Motor");
                System.out.println("2. Mobil");
                System.out.println("3. Bus");

                System.out.print("Masukkan pilihan: ");
                pilihan = input.nextInt();

                switch (pilihan) {

                    case 1:
                        kendaraan = new Motor();
                        break;

                    case 2:
                        kendaraan = new Mobil();
                        break;

                    case 3:
                        kendaraan = new Bus();
                        break;

                    default:
                        throw new IllegalArgumentException(
                            "Pilihan kendaraan tidak tersedia!"
                        );
                }

                System.out.print("Masukkan lama parkir (jam): ");
                jam = input.nextInt();

                if (jam<=0) {
                    throw new IllegalArgumentException(
                        "Lama parkir harus lebih dari 0 jam!"
                    );
                }

                biaya = kendaraan.hitungBiaya(jam);

                System.out.println("======STRUK PARKIR======");
                System.out.println("Jenis Kendaraan : "
                        + kendaraan.jenisKendaraan());
                System.out.println("Lama Parkir     : " + jam + " jam");
                System.out.println("Tarif Per Jam   : Rp "
                        + (biaya / jam));
                System.out.println("--------------------------------");
                System.out.println("Total Biaya     : Rp " + biaya);
                System.out.println("Terima kasih telah parkir!");

                break;

            }catch(InputMismatchException e){

                System.out.println(
                    "Error: Input harus berupa bilangan bulat!"
                );
                input.nextLine();

            } catch (IllegalArgumentException e){

                System.out.println("Error: " + e.getMessage());

            } finally {

                System.out.println("Percobaan input selesai.");

            }
        }

        input.close();
    }
}
