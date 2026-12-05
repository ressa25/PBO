package quiz;

public class hewanberacun extends hewan {
    private String alatPertahanan;

    public hewanberacun(String nama, String habitat, int umur, String alatPertahanan) {
        super(nama, habitat, umur);
        this.alatPertahanan = alatPertahanan;
    }

    @Override
    public void bertahanHidup() {
        super.catatAksi("Pertahanan menggunakan racun");

        System.out.println(nama +
            " memiliki " + alatPertahanan);
    }
}