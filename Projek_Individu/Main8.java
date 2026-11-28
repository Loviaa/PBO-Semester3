package Projek_Individu;
import java.util.Scanner;

// CLASS UTAMA (MAIN CLASS)
public class Main8 {

    static int jumlahTransaksi = 0; //nyimpan jumlah transaksi

    static void tampilJumlahTransaksi() {
        System.out.println("Total transaksi berhasil : " + jumlahTransaksi);
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Laundry7 laundry = new Laundry7();

        double totalbiaya, diskon, totalbayar;
        double berat;

        int pilihjenis, pilihlayanan;
        int nomorPakaian = 0;

        // Deklarasi object class induk - untuk menampung objek dari subclass.
        Pakaian pakaian = null;
        Layanan layanan = null;

        // Menyimpan daftar pakaian menggunakan String
        String daftarPakaian = "";

        System.out.println("==============================");
        System.out.println("        Program Laundry       ");
        System.out.println("==============================");

        System.out.print("Nama Pelanggan : ");
        laundry.setNamapelanggan(input.nextLine());

        System.out.print("No Telephone   : ");
        laundry.setNohp(input.nextLine());

        // Validasi berat cucian
        do {
            System.out.print("\nMasukkan Berat Cucian (Kg) : ");
            berat = input.nextDouble();

            if (berat <= 0) {
                System.out.println("Berat cucian harus lebih dari 0 Kg!");
            }

        } while (berat <= 0);

        laundry.setBeratpakaian(berat);
        input.nextLine();

        // Perulangan untuk menambahkan pakaian
        String tambah = "y";
        //tambah jenis pakaian dalam satu transaksi.
        while (tambah.equalsIgnoreCase("y")) {

            System.out.println("\n------------------------------");
            System.out.println("        Jenis Pakaian         ");
            System.out.println("------------------------------");
            System.out.println("1. Kaos");
            System.out.println("2. Kemeja");
            System.out.println("3. Celana");
            System.out.println("4. Jeans");
            System.out.println("5. Jaket");
            System.out.println("6. Selimut");

            System.out.print("\nPilih jenis (1-6) : ");
            pilihjenis = input.nextInt();
            input.nextLine();

                // Validasi pilihan pakaian
                if (pilihjenis < 1 || pilihjenis > 6) {
                    System.out.println("Jenis pakaian tidak tersedia!");
                    continue;
                }

                if (pilihjenis == 4) {

                    // Jeans tidak perlu memilih warna
                    pakaian = new Jeans();

                } else {

                    String warna;

                    System.out.print("Warna : ");
                    warna = input.nextLine();

                    // Menentukan object berdasarkan pilihan
                    switch (pilihjenis) {
                        case 1:
                            pakaian = new Kaos(warna);
                            break;

                        case 2:
                            pakaian = new Kemeja(warna);
                            break;

                        case 3:
                            pakaian = new Celana(warna);
                            break;

                        case 5:
                            pakaian = new Jaket(warna);
                            break;

                        case 6:
                            pakaian = new Selimut(warna);
                            break;
                    }
                }

                // Input jumlah pakaian (validasi harus lebih dari 0)
                int jumlah;
                do {
                    System.out.print("Jumlah (pcs) : ");
                    jumlah = input.nextInt();

                    if (jumlah <= 0) {
                        System.out.println("Jumlah harus lebih dari 0!");
                    }

                } while (jumlah <= 0);
                input.nextLine();

                // Menyimpan informasi pakaian ke String
                nomorPakaian++;
                daftarPakaian += nomorPakaian + ". " + pakaian.getJenis()
                        + " (" + jumlah + " pcs)\n";

                // Menampilkan warna jika ditentukan
                if (!pakaian.getWarna().equalsIgnoreCase("Tidak ditentukan")) {
                    daftarPakaian += "   Warna : " + pakaian.getWarna() + "\n";
                }

                // Menampilkan catatan jika tersedia
                // (otomatis memakai versi milik anaknya: overriding)
                if (!pakaian.getCatatan().isEmpty()) {
                    daftarPakaian += "   Catatan : " + pakaian.getCatatan() + "\n";
                }

                System.out.println("Pakaian berhasil ditambahkan!");
                System.out.print("\nTambah pakaian lagi? (y/n) : ");
                tambah = input.nextLine();
            }

                // Perulangan untuk memilih layanan
                while (layanan == null) {

                    System.out.println("\n------------------------------");
                    System.out.println("        Pilih Layanan         ");
                    System.out.println("------------------------------");
                    System.out.println("1. Reguler - Rp7000/Kg");
                    System.out.println("2. Express - Rp10000/Kg");
                    System.out.println("3. Sameday - Rp15000/Kg");

                    System.out.print("\nPilih layanan (1-3) : ");
                    pilihlayanan = input.nextInt();

                    // Variabel bertipe induk (Layanan) boleh diisi objek anak
                    switch (pilihlayanan) {
                        case 1:
                            layanan = new Reguler();
                            break;

                        case 2:
                            layanan = new Express();
                            break;

                        case 3:
                            layanan = new Sameday();
                            break;

                        default:
                            System.out.println("Layanan tidak tersedia!");
                    }
                }
                        // Mengatur data layanan
                        laundry.setNamalayanan(layanan.getNamaLayanan());
                        laundry.setHargaperkg(layanan.getHargaPerKg());
                        totalbiaya = laundry.hitungtotal();

                        // Menghitung diskon 10%
                        if (totalbiaya > 50000) {
                            diskon = laundry.hitungdiskon(totalbiaya);
                        } else {
                            diskon = 0;
                        }

                        // Menghitung total pembayaran
                        totalbayar = totalbiaya - diskon;

                        // Menampilkan struk laundry
                        System.out.println("\n==============================");
                        System.out.println("         Struk Laundry        ");
                        System.out.println("==============================");

                        System.out.println("Nama Pelanggan : " + laundry.getNamapelanggan());
                        System.out.println("No Telephone   : " + laundry.getNohp());

                        System.out.println("------------------------------");
                        System.out.println("Daftar Pakaian :");

                        System.out.print(daftarPakaian);

                        // Menampilkan informasi layanan
                        System.out.println("------------------------------");
                        System.out.println("Layanan        : " + layanan.getNamaLayanan());
                        System.out.println("Estimasi       : " + layanan.getEstimasi());
                        System.out.println("Berat Cucian   : " + laundry.getBeratpakaian() + " Kg");

                        // Menampilkan rincian pembayaran
                        System.out.println("------------------------------");
                        System.out.println("Total Biaya    : Rp. " + totalbiaya);

                        if (totalbiaya > 50000) {
                            System.out.println("Selamat! Anda mendapatkan diskon 10%");
                        } else {
                            System.out.println("Belum memenuhi syarat diskon");
                        }

                        System.out.println("Diskon         : Rp. " + diskon);
                        System.out.println("Total Bayar    : Rp. " + totalbayar);

                        // Penutup transaksi
                        System.out.println("==============================");
                        System.out.println("Terimakasih telah memakai layanan kami");

                        // Pertemuan 7: ubah static variable, panggil static method
                        jumlahTransaksi++;
                        tampilJumlahTransaksi();
    }
}
