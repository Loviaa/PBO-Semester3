package Pertemuan12;

public class Motor extends Kendaraan {

    public Motor() {
        jenisKendaraan = "Motor";
        tarifPerJam = 2000;
    }

    @Override
    public int hitungBiaya(int jam) {
        return tarifPerJam * jam;
    }

}