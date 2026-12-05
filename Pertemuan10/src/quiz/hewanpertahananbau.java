package quiz;

public class hewanpertahananbau extends hewan{
    private String cairanPertahanan;

    public hewanpertahananbau(String nama, String habitat, int umur, String cairanPertahanan) {
        super(nama, habitat, umur);
        this.cairanPertahanan = cairanPertahanan;
    }

    @Override
    public void bertahanHidup() {
        super.catatAksi("Pertahanan dengan bau");

        System.out.println(nama +
            " mengeluarkan " + cairanPertahanan);
    }
}