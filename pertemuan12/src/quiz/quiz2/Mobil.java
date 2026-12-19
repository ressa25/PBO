package quiz.quiz2;

public class Mobil extends Kendaraan {

    @Override
    public int hitungBiaya(int jam) {
        return jam * 5000;
    }

    @Override
    public String jenisKendaraan() {
        return "Mobil";
    }
}

