package penyewaan;

public class penyewaan{
    private String nama;
    protected String jenisKamera;
    private double harga;
    private int hari;

public penyewaan(
    String nama,
    String jenisKamera,
    double harga,
    int hari) {

        this.nama = nama;
        this.jenisKamera = jenisKamera;
        setHarga(harga);
        setHari(hari);
    }
    
    public String getNama(){
        return nama;
    }

    public String getJenisKamera(){
        return jenisKamera;
    }

    public double getHarga(){
        return harga;
    }

    public int getHari(){
        return hari;
    }

    public void setNama(String nama){
        this.nama = nama;
    }

    public void setJenisKamera(String jenisKamera){
        this.jenisKamera = jenisKamera;
    }

    public void setHarga(double harga){
        if (harga > 0) {
            this.harga = harga;
        }else{
            this.harga = 0;
        }
    }

    public void setHari(int hari){
        if (hari > 0){
            this.hari = hari;
        }else{
            this.hari = 0;
        }
    }
    
    public double getsubTotal(){
        return harga*hari;
    }

    public double getDiskon(){
        if( hari > 3){
            return getsubTotal() * 0.10;
        }
        return 0;
    }

    public double getTotal(){
        return getsubTotal() - getDiskon();
    }
}
