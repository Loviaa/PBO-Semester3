package Pertemuan09;

// class induk
public class Layanan9 {
    private String namaLayanan;
    private double hargaPerKg;

    public Layanan9() {
    }

    public Layanan9(String namaLayanan, double hargaPerKg) {
        this.namaLayanan = namaLayanan;
        this.hargaPerKg = hargaPerKg;
    }

    public String getNamaLayanan() {
        return namaLayanan;
    }

    public double getHargaPerKg() {
        return hargaPerKg;
    }

    public String getEstimasi() {
        return "Estimasi 2-3 hari";
    }
}

// class turunan
class Reguler extends Layanan9 {
    public Reguler() {
        super("Reguler", 7000);
    }
}

class Express extends Layanan9 {
    public Express() {
        super("Express", 10000);
    }

    @Override
    public String getEstimasi() {
        return "Estimasi 1 hari";
    }
}

// DIPERBAIKI: extends Layanan9 (sebelumnya extends Express) dan harga 15000
class Sameday extends Layanan9 {
    public Sameday() {
        super("Sameday", 15000);
    }

    @Override
    public String getEstimasi() {
        return "Estimasi hari yang sama";
    }
}