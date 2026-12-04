package Pertemuan10;

// SUBCLASS
public class Terbang extends Hewan {

    public Terbang(String nama, String jenisHewan, String jenisMakanan) {
        super(nama, jenisHewan, jenisMakanan);
    }

    @Override
    public void infoHewan() {
        System.out.println("\n=== HEWAN TERBANG ===");
        super.infoHewan();  // Memanggil method milik superclass
        System.out.println("Cara Bergerak: Terbang menggunakan sayapnya");
    }
}