package penyewaan;

public class mirrorless extends penyewaan {
    
    public mirrorless(String nama, int hari) {
        super(
            nama,
            kamera.getNamaKamera(2),
            kamera.getHargaKamera(2),
            hari
        );
    }

    // Method Overriding
    @Override
    public String getJenisKamera() {
        return "Mirrorless";
    }

    
}
