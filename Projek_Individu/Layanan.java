package Projek_Individu;
// Multilevel - subclass diwariskan kembali kepada subclass lainnya.

// CLASS INDUK (PARENT)
public class Layanan {

    // Atribut private (Encapsulation)
    private String namaLayanan;
    private double hargaPerKg;

    // Constructor class induk
    public Layanan(String namaLayanan, double hargaPerKg) {
        this.namaLayanan = namaLayanan;
        this.hargaPerKg = hargaPerKg;
    }

    // Getter nama layanan
    public String getNamaLayanan() {
        return namaLayanan;
    }

    // Getter harga per kg
    public double getHargaPerKg() {
        return hargaPerKg;
    }

    // Method estimasi bawaan
    public String getEstimasi() {
        return "Sesuai antrian";
    }
}

// CLASS ANAK (SUBCLASS)
class Reguler extends Layanan {

    public Reguler() {
        super("Reguler", 7000);
    }

    // Overriding method estimasi
    @Override
    public String getEstimasi() {
        return "2-3 hari";
    }
}

// CLASS ANAK (SUBCLASS)
class Express extends Layanan {

    public Express() {
        super("Express", 10000);
    }

    // Constructor untuk Sameday
    protected Express(String nama, double harga) {
        super(nama, harga);
    }

    // Overriding method estimasi
    @Override
    public String getEstimasi() {
        return "1 hari";
    }
}

// MULTILEVEL INHERITANCE
class Sameday extends Express {

    public Sameday() {
        super("Sameday", 15000);
    }

    // Overriding method estimasi
    @Override
    public String getEstimasi() {
        return "3-6 jam (selesai hari ini)";
    }
}
