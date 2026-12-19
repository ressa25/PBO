package quiz.quiz3;

public class Pengiriman {

    protected String namaLayanan;

    public Pengiriman(String namaLayanan) {
        this.namaLayanan = namaLayanan;
    }

    public int getTarifPerKg(){
        return 10000;
    }

    public int getBiayaTambahan() {
        return 0;
    }

    public int hitungBiaya(int berat){
        return berat * getTarifPerKg() + getBiayaTambahan();
    }

    public String getNamaLayanan(){
        return namaLayanan;
    }
}
