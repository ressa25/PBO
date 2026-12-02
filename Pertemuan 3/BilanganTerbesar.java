import java.util.Scanner;

public class BilanganTerbesar {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan bilangan pertama : ");
        double a = input.nextDouble();
        System.out.print("Masukkan bilangan kedua   : ");
        double b = input.nextDouble();

        if (a > b) {
            System.out.println("Bilangan terbesar adalah " + a);
        } else if (b > a) {
            System.out.println("Bilangan terbesar adalah " + b);
        } else {
            System.out.println("Kedua bilangan sama besar");
        }

        input.close();
    }
}