package Pertemuan12;

public class Mobil extends Kendaraan {

    public Mobil() {
        jenisKendaraan = "Mobil";
        tarifPerJam = 5000;
    }

    @Override
    public int hitungBiaya(int jam) {
        return tarifPerJam * jam;
    }

}
