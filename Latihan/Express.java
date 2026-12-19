package Latihan;

public class Express extends Pengiriman {

    @Override
    public void hitungBiaya() {

        int biaya = 25000;

        System.out.println("Jenis pengiriman: Express");
        System.out.println("Biaya pengiriman: Rp" + biaya);

    }

}
