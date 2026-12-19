package Pertemuan12;

public class Bus extends Kendaraan {

    public Bus() {
        jenisKendaraan = "Bus";
        tarifPerJam = 10000;
    }

    @Override
    public int hitungBiaya(int jam) {
        return tarifPerJam * jam;
    }

}

