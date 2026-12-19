package Pertemuan12;

public class Reguler extends Pengiriman {

    public Reguler() {
        super();
        namaLayanan = "Reguler";
        tarifPerKg = 10000;
        biayaTambahan = 0;
    }

    @Override
    public int hitungBiaya(int berat) throws Exception {
        return (tarifPerKg * berat) + biayaTambahan;
    }
}