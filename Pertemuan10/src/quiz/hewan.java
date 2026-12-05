package quiz;

public class hewan{
    public String nama;
    private String habitat;
    protected int umur;

    //constuctor
    public hewan(String nama, String habitat, int umur) {
        this.nama = nama;
        this.habitat = habitat;
        this.umur = umur;
    }
    
    //method private digunain buat nampilin umur hewan
    private void cekUmur() {
        System.out.println("Umur: " + umur + " tahun");
    }

    //method proctected 
    protected String getHabitat() {
        return habitat; //digunain buat ngambil nilai habitat
    }

    protected void catatAksi(String aksi) {
        System.out.println("Catatan aksi: " + aksi); //digunain buat mencatat tindakan yang di lakukan hewan
    }

    //method public digunakan untuk menampilkan informasi hewan
    public void info() {
        System.out.println("Nama: " + nama);
        System.out.println("Habitat: " + getHabitat());
        cekUmur();
    }

    //method bertahan hidup untuk menampilkan cara hewan bertahan hidup
    public void bertahanHidup() {
        System.out.println("Hewan memiliki cara bertahan hidup");
    }
}