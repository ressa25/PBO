package quiz;

public class hewanmenyamar extends hewan{
    private String polaKamuflase;

    public hewanmenyamar(String nama, String habitat, int umur, String polaKamuflase) {
        super(nama, habitat, umur);
        this.polaKamuflase = polaKamuflase;
    }

    @Override
    public void bertahanHidup() {
        super.catatAksi("Kamuflase");

        System.out.println(nama +
            " menyamar menggunakan " + polaKamuflase);
    }
}