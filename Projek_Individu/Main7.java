package Projek_Individu;
import java.util.Scanner;

// Pertemuan 7 (Memory Management)
public class Main7 {

    // [BARU] STATIC VARIABLE (Slide 9, 26)
    // Hanya ada 1 salinan di static space (heap), dipakai bersama
    static int jumlahTransaksi = 0;

    // [BARU] STATIC METHOD (Slide 9)
    // Bisa dipanggil langsung tanpa membuat objek
    static void tampilJumlahTransaksi() {
        System.out.println("Total transaksi berhasil : " + jumlahTransaksi);
    }

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        // [BARU] OBJECT CREATION (Slide 14, 27)
        // Objek dibuat di HEAP, variabel laundry (referensi) ada di STACK (call frame main)
        Laundry7 laundry = new Laundry7();

        // [BARU] CALL FRAME - variabel sederhana (Slide 22-24)
        // Variabel ini ada di call frame main
        double totalbiaya, diskon, totalbayar;
        int pilihlayanan;

        System.out.println("==============================");
        System.out.println("        Program Laundry       ");
        System.out.println("==============================");

        System.out.print("Nama Pelanggan : ");
        String nama = input.nextLine();
        laundry.setNamapelanggan(nama);

        System.out.print("No Telephone   : ");
        String nomor = input.nextLine();
        laundry.setNohp(nomor);

        System.out.println("------------------------------");
        System.out.println("        Pilih Layanan         ");
        System.out.println("------------------------------");
        System.out.println("1. Layanan Reguler - 7000/Kg");
        System.out.println("2. Layanan Express - 10000/Kg");
        System.out.println("3. Layanan Sameday - 15000/Kg");

        System.out.print("Pilih layanan (1-3) : ");
        pilihlayanan = input.nextInt();

        switch (pilihlayanan) {
            case 1:
                laundry.setNamalayanan("Reguler");
                laundry.setHargaperkg(7000);
                break;

            case 2:
                laundry.setNamalayanan("Express");
                laundry.setHargaperkg(10000);
                break;

            case 3:
                laundry.setNamalayanan("Sameday");
                laundry.setHargaperkg(15000);
                break;

            default:
                laundry.setNamalayanan("Tidak tersedia");
                laundry.setHargaperkg(0);
                System.out.println("Layanan tidak tersedia");
        }

        if (laundry.getHargaperkg() > 0) {

            System.out.print("Masukkan Berat Pakaian (Kg) : ");
            double berat = input.nextDouble();

            laundry.setBeratpakaian(berat);

            if (laundry.getBeratpakaian() > 0) {

                // [BARU] CALLING SEQUENCE 
                // main memanggil hitungtotal() -> call frame baru dibuat,
                // lalu dihapus (pop) saat method selesai (return)
                totalbiaya = laundry.hitungtotal();

                // cek diskon
                if (totalbiaya > 50000) {
                    // [BARU] main memanggil hitungdiskon(); totalbiaya jadi parameter
                    diskon = laundry.hitungdiskon(totalbiaya);
                } else {
                    diskon = 0;
                }

                // Menghitung total setelah diskon
                totalbayar = totalbiaya - diskon;

                // Menampilkan struk laundry
                System.out.println("==============================");
                System.out.println("         Struk Laundry        ");
                System.out.println("==============================");

                System.out.println("Nama Pelanggan : " + laundry.getNamapelanggan());
                System.out.println("No Telephone   : " + laundry.getNohp());
                System.out.println("Layanan        : " + laundry.getNamalayanan());
                System.out.println("Berat Pakaian  : " + laundry.getBeratpakaian() + " Kg");
                System.out.println("------------------------------");
                System.out.println("Total Biaya    : Rp. " + totalbiaya);

                if (totalbiaya > 50000) {
                    System.out.println("Selamat! Anda mendapatkan diskon 10%");
                } else {
                    System.out.println("Belum memenuhi syarat diskon");
                }

                System.out.println("Diskon         : Rp. " + diskon);
                System.out.println("Total Bayar    : Rp. " + totalbayar);

                System.out.println("==============================");
                System.out.println("Terimakasih telah memakai layanan kami");

                // [BARU] Ubah static variable dan panggil static method
                jumlahTransaksi++;
                tampilJumlahTransaksi();

            } else {
                System.out.println("Berat Pakaian harus lebih dari 0");
            }
        }
    }
}