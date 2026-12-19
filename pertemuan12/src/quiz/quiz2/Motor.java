package quiz.quiz2;

public class Motor extends Kendaraan {

    @Override
    public int hitungBiaya(int jam) {
        return jam * 2000;
    }

    @Override
    public String jenisKendaraan() {
        return "Motor";
    }
}

