package quiz.quiz2;

public class Bus extends Kendaraan {

    @Override
    public int hitungBiaya(int jam) {
        return jam * 10000;
    }

    @Override
    public String jenisKendaraan() {
        return "Bus";
    }
}
