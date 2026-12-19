package Latihan;

public class Reguler extends Pengiriman {

    @Override
    public void hitungBiaya() {

        int biaya = 10000;

        System.out.println("Jenis pengiriman: Reguler");
        System.out.println("Biaya pengiriman: Rp" + biaya);

    }

}
