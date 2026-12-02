package penyewaan;

public class kamera {

    public static double getHargaKamera(int pilihan) {
        switch (pilihan) {
            case 1:
                return 150000;
            case 2:
                return 200000;
            default:
                return 0;
        }
    }

    public static String getNamaKamera(int pilihan) {
        switch (pilihan) {
            case 1:
                return "DSLR";
            case 2:
                return "Mirrorless";
            default:
                return "Tidak valid";
        }
    }
}

