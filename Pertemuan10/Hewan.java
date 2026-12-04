package Pertemuan10;
// SUPERCLASS
public class Hewan {
    // Atribut private
    private String nama;
    private String jenisHewan;
    private String jenisMakanan;

    // Constructor
    public Hewan(String nama, String jenisHewan, String jenisMakanan) {
        this.nama = nama;
        this.jenisHewan = jenisHewan;
        this.jenisMakanan = jenisMakanan;
    }

    // Getter
    public String getNama() {
        return nama;
    }

    // Method public
    public String getJenisHewan() {
        return jenisHewan;
    }

    // Method protected
    protected String getJenisMakanan() {
        return jenisMakanan;
    }

    // Method untuk menampilkan informasi
    public void infoHewan() {
        System.out.println("Nama: " + nama);
        System.out.println("Jenis Hewan: " + jenisHewan);
        System.out.println("Jenis Makanan: " + jenisMakanan);
    }
}