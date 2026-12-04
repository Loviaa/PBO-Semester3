package Pertemuan10;

// SUBCLASS
public class Berenang extends Hewan {

    //constructor
    public Berenang(String nama, String jenisHewan, String jenisMakanan) {
        super(nama, jenisHewan, jenisMakanan);
    }

    @Override
    public void infoHewan() {
        System.out.println("\n=== HEWAN BERENANG ===");
        super.infoHewan();      //manggil method
        System.out.println("Cara Bergerak: Berenang menggunakan sirip dan ekornya");
    }
}
