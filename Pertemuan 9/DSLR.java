package penyewaan;

public class DSLR extends penyewaan{
    public DSLR (String nama, int hari){
        super(
            nama,
            kamera.getNamaKamera(1),
            kamera.getHargaKamera(1),
            hari
        );
    }
    @Override 
    public String getJenisKamera(){
        return "DSLR";
    }
}

