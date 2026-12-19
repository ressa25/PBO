package quiz.quiz3;

public class ExpressPremium extends Express{

    public ExpressPremium(){
        super();
        namaLayanan = "Express Premium";
    }

    @Override
    public int getBiayaTambahan() {
        return 15000;
    }

    @Override
    public int hitungBiaya(int berat){
        return super.hitungBiaya(berat) + getBiayaTambahan();
    }
}
