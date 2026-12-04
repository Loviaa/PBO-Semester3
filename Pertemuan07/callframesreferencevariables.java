package Pertemuan07;

public  class callframesreferencevariables {

    // Class untuk membuat object pelanggan
    static class Pelanggan {
        String nama;

        Pelanggan(String nama) {
            this.nama = nama;
        }
    }
    // Method untuk mengubah nama melalui reference variable
    static void ubahNama(Pelanggan data) {
        
        System.out.println("Nama sebelum diubah : " + data.nama);
        data.nama = "Nisa Abdullah";
        System.out.println("Nama setelah diubah : " + data.nama);
    }

    // Method utama
    public static void main(String[] args) {

        // Membuat object pelanggan
        Pelanggan pelanggan = new Pelanggan("Lovia Pebri Melati");
        System.out.println("Nama awal di Main   : " + pelanggan.nama);

        // Mengirim referensi object ke method ubahNama
        ubahNama(pelanggan);
        System.out.println("Nama akhir di Main  : " + pelanggan.nama);
    } 
}
