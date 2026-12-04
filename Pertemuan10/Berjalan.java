package Pertemuan10;

// SUBCLASS
public class Berjalan extends Hewan {

    //constructor 
    public Berjalan(String nama, String jenisHewan, String jenisMakanan) {
        super(nama, jenisHewan, jenisMakanan);
    }

    @Override
    public void infoHewan() {
        System.out.println("\n=== HEWAN BERJALAN ===");
        super.infoHewan();  //manggil constructor class induk 
        System.out.println("Cara Bergerak: Berjalan menggunakan kakinya");
    }
}