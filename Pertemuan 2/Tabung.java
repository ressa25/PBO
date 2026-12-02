import java.util.Scanner;

public class Tabung{
    public static void main(String[] args){
        Scanner input = new Scanner(System.in);

        System.out.println("===menghitung tabung===");
        System.out.print("masukkan jari-jari");
        double jari_jari = input.nextDouble();
        System.out.print("masukkan tinggi");
        double tinggi = input.nextDouble();

        double L = 2 * Math.PI * jari_jari * (jari_jari + tinggi);
        System.out.println("Luas permukaan tabung = " + L);

        input.close();
    }
}