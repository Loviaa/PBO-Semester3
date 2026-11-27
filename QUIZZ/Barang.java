package QUIZZ;

public class Barang {

    // Atribut private
    private String kodeBarang;
    private String namaBarang;
    private double harga;
    private int stok;

    // Constructor
    public Barang(String kodeBarang, String namaBarang, double harga, int stok) {
        if (harga <= 0) {
            throw new IllegalArgumentException("Harga harus lebih dari 0!");
        }

        if (stok < 0) {
            throw new IllegalArgumentException("Stok tidak boleh negatif!");
        }

        this.kodeBarang = kodeBarang;
        this.namaBarang = namaBarang;
        this.harga = harga;
        this.stok = stok;
    }

    // Getter
    public String getKodeBarang() {
        return kodeBarang;
    }

    public String getNamaBarang() {
        return namaBarang;
    }

    public double getHarga() {
        return harga;
    }

    public int getStok() {
        return stok;
    }

    // Method tambah stok
    public void tambahStok(int jumlah) {
        if (jumlah <= 0) {
            System.out.println("Jumlah stok harus lebih dari 0!");
        } else {
            stok += jumlah;
            System.out.println("Stok berhasil ditambahkan.");
        }
    }

    // Method jual barang
    public boolean jualBarang(int jumlah) {
        if (jumlah <= 0) {
            System.out.println("Jumlah pembelian harus lebih dari 0!");
            return false;
        }

        if (jumlah > stok) {
            System.out.println("Stok tidak mencukupi!");
            return false;
        }

        stok -= jumlah;
        return true;
    }

    // Method hitung total
    public double hitungTotal(int jumlah) {
        double subtotal = harga * jumlah;
        double diskon = 0;

        if (subtotal >= 500000) {
            diskon = subtotal * 0.10;
        }

        return subtotal - diskon;
    }
}
