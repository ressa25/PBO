package quiz.quiz3;

public class Express extends Pengiriman {

    public Express(){
        super("Express");
    }

    @Override
    public int getTarifPerKg(){
        return 20000;
    }

    @Override
    public int hitungBiaya(int berat) {
        return berat * getTarifPerKg();
    }
}