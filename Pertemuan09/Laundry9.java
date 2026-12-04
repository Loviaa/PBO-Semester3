package Pertemuan09;
//LIVE CODING

// Pertemuan 7 (Memory Management)
public class Laundry9 {
    // Atribut dibuat private
    private String namapelanggan;
    private String nohp;
    private String namalayanan;
    private double hargaperkg;
    private double beratpakaian;

    public Laundry9() {
        namapelanggan = "";
        nohp = "";
        namalayanan = "";
        hargaperkg = 0;
        beratpakaian = 0;
    }

    // Setter nama pelanggan
    public void setNamapelanggan(String nama) {
        this.namapelanggan = nama;
    }

    // Getter nama pelanggan
    public String getNamapelanggan() {
        return namapelanggan;
    }

    // Setter nomor telepon
    public void setNohp(String nomor) {
        this.nohp = nomor;
    }

    // Getter nomor telepon
    public String getNohp() {
        return nohp;
    }

    // Setter nama layanan
    public void setNamalayanan(String layanan) {
        this.namalayanan = layanan;
    }

    // Getter nama layanan
    public String getNamalayanan() {
        return namalayanan;
    }

    // Setter harga per kg
    public void setHargaperkg(double harga) {
        if (harga > 0) {
            this.hargaperkg = harga;
        } else {
            this.hargaperkg = 0;
        }
    }

    // Getter harga per kg
    public double getHargaperkg() {
        return hargaperkg;
    }

    // Setter berat pakaian
    public void setBeratpakaian(double berat) {
        if (berat > 0) {
            this.beratpakaian = berat;
        } else {
            this.beratpakaian = 0;
        }
    }

    // Getter berat pakaian
    public double getBeratpakaian() {
        return beratpakaian;
    }

    // Method menghitung total biaya
    public double hitungtotal() {
        return hargaperkg * beratpakaian;
    }

    // Method menghitung diskon 10%
    public double hitungdiskon(double totalbiaya) {
        return totalbiaya * 0.10;
    }
}