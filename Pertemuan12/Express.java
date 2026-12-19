package Pertemuan12;

public class Express extends Pengiriman {

    public Express() {
        super();
        namaLayanan = "Express";
        tarifPerKg = 20000;
        biayaTambahan = 5000;
    }

    @Override
    public int hitungBiaya(int berat) throws Exception {
        return (tarifPerKg * berat) + biayaTambahan;
    }
}