package Pertemuan12;

public class ExpressPremium extends Express {

    public ExpressPremium() {
        super();
        namaLayanan = "Express Premium";
        biayaTambahan = 15000;
    }

    @Override
    public int hitungBiaya(int berat) throws Exception {
        return (tarifPerKg * berat) + biayaTambahan;
    }
}