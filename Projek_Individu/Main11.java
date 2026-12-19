package Projek_Individu;
import java.util.Scanner;
import java.util.InputMismatchException;   // [BARU P11]

public class Main11 {

    // [Pertemuan 7] 
    static int jumlahTransaksi = 0; //ngitung transaksi yang berhasil slma program jalan 
    // [Pertemuan 4 + 7] Fungsi void tanpa parameter, static method (dipanggil tanpa objek)
    static void tampilJumlahTransaksi() {
        System.out.println("Total transaksi berhasil : " + jumlahTransaksi);
    }

    // [BARU P11] Pertemuan 11: try-catch untuk input angka bulat
    // while (true) : mengulang input jika bukan angka
    // break        : mengakhiri perulangan ketika input valid
    static int bacaInt(Scanner input) {
        int angka = 0;

        while (true) {
            try {
                angka = input.nextInt();
                break;
            } catch (InputMismatchException e) {
                System.out.print("Input harus berupa angka! Coba lagi: ");
                input.nextLine(); // membuang input yang salah
            }
        }
        return angka;
    }

    // [BARU P11] Pertemuan 11: try-catch untuk input angka desimal (berat cucian)
    static double bacaDouble(Scanner input) {
        double angka = 0;

        while (true) {
            try {
                angka = input.nextDouble();
                break;
            } catch (InputMismatchException e) {
                System.out.print("Input harus berupa angka! Coba lagi: ");
                input.nextLine(); // membuang input yang salah
            }
        }
        return angka;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // [Pertemuan 6-7] Objek dibuat di heap, variabel laundry (referensi) di stack
        Laundry7 laundry = new Laundry7();

        // [Pertemuan 2] Deklarasi variabel dan tipe data
        String nama, noTelp;
        String daftarPakaian = ""; //Program harus mengumpulkan ketiga informasi biar ada di struk
        String warna = "";

        double berat;
        double totalBiaya, diskon = 0, totalBayar;

        int pilihanPakaian, pilihanWarna;
        int jumlah, pilihanLayanan, tambah;
        int nomor = 1;

        // [Pertemuan 10] Variabel bertipe INDUK, bisa nampung objek dari class anaknya.
        Pakaian pakaian;
        Layanan layanan;

        System.out.println("===== LAUNDRY =====");

        // [Pertemuan 2] Input data pelanggan
        System.out.print("Nama Pelanggan : ");
        nama = input.nextLine();

        System.out.print("No Telephone : ");
        noTelp = input.nextLine();

        // [Pertemuan 3] Validasi berat cucian
        // input harus dilakukan minimal satu kali sebelum kondisinya diperiksa
        do {
            System.out.print("Berat cucian (Kg) : ");
            berat = bacaDouble(input); // [UBAH P11] sebelumnya input.nextDouble()

            if (berat <= 0) {
                System.out.println("Berat harus lebih dari 0!");
            }

        } while (berat <= 0); //ngulang input sampai berat lebih dari 0.

        // Input daftar pakaian (diulang selama pengguna memilih "Ya")
        do {
            System.out.println("\nJenis Pakaian:");
            System.out.println("1. Kaos");
            System.out.println("2. Kemeja");
            System.out.println("3. Celana");
            System.out.println("4. Jeans");
            System.out.println("5. Jaket");
            System.out.println("6. Selimut");
            System.out.print("Pilih jenis (1-6): ");
            pilihanPakaian = bacaInt(input); // [UBAH P11] sebelumnya input.nextInt()

            // [Pertemuan 3] || artinya salah satu kondisi benar sudah cukup
            if (pilihanPakaian < 1 || pilihanPakaian > 6) {
                System.out.println("Pilihan tidak tersedia!");
                tambah = 1; //ketika pilihan tidak valid, perulangan tetap berjalan.
                continue; //kembali ke awal perulangan.
            }

            // Jeans tidak perlu warna
            warna = "-";

            if (pilihanPakaian != 4) {
                System.out.println("\nKategori warna:");
                System.out.println("1. Putih");
                System.out.println("2. Warna lain");
                System.out.print("Pilih kategori warna: ");
                pilihanWarna = bacaInt(input); // [UBAH P11] sebelumnya input.nextInt()

                while (pilihanWarna < 1 || pilihanWarna > 2) {
                    System.out.println("Pilihan warna tidak tersedia!");
                    System.out.print("Pilih kategori warna: ");
                    pilihanWarna = bacaInt(input); // [UBAH P11] sebelumnya input.nextInt()
                }

                if (pilihanWarna == 1) {
                    warna = "Putih";
                } else {
                    System.out.print("Masukkan warna pakaian: ");
                    warna = input.next();
                }
            }

            // Input jumlah pakaian
            System.out.print("Jumlah (pcs): ");
            jumlah = bacaInt(input); // [UBAH P11] sebelumnya input.nextInt()

            while (jumlah <= 0) {
                System.out.println("Jumlah harus lebih dari 0!");
                System.out.print("Jumlah (pcs): ");
                jumlah = bacaInt(input); // [UBAH P11] sebelumnya input.nextInt()
            }

            // [Pertemuan 3] switch case
            // [Pertemuan 8-10] Objek anak disimpan di variabel induk (Pakaian)
            switch (pilihanPakaian) {
                case 1:
                    pakaian = new Kaos(warna); //program buat objek Kaos.
                    break; //program keluar dari blok switch
                case 2:
                    pakaian = new Kemeja(warna);
                    break;
                case 3:
                    pakaian = new Celana(warna);
                    break;
                case 4:
                    pakaian = new Jeans();
                    break;
                case 5:
                    pakaian = new Jaket(warna);
                    break;
                case 6:                                  // [PERBAIKAN] sebelumnya default
                    pakaian = new Selimut(warna);
                    break;
                default:                                 // [PERBAIKAN] kalau tidak ada yang cocok
                    System.out.println("Pilihan tidak tersedia!");
                    tambah = 1;
                    continue;                            // kembali ke awal perulangan
            }   //milih jenis pakaian berdsr nomor. jadi harus nentuin objek mana yang harus dibuat

            // [Pertemuan 10] Satu kode untuk semua jenis pakaian
            daftarPakaian += nomor + ". " + pakaian.getJenis()
                    + " (" + jumlah + " pcs)\n";

            if (pilihanPakaian != 4) {
                daftarPakaian += "   Warna : " + pakaian.getWarna() + "\n";
            }

            // [Pertemuan 10] Polymorphism: method sama, hasil beda tergantung objeknya
            // (Jeans = "terbalik", pakaian putih = "dicuci terpisah", lainnya = "-")
            daftarPakaian += "   Catatan : " + pakaian.getCatatan() + "\n";

            nomor++; //no urut 

            System.out.println("\nPakaian berhasil ditambahkan!");
            System.out.println("Tambah pakaian lagi?");
            System.out.println("1. Ya");
            System.out.println("2. Tidak");
            System.out.print("Pilih: ");
            tambah = bacaInt(input); // [UBAH P11] sebelumnya input.nextInt()

            while (tambah < 1 || tambah > 2) {
                System.out.println("Pilihan tidak tersedia!");
                System.out.print("Pilih 1 atau 2: ");
                tambah = bacaInt(input); // [UBAH P11] sebelumnya input.nextInt()
            }

        } while (tambah == 1); //kembali milih pakaian

        // Memilih layanan
        System.out.println("\nPilih Layanan:");
        System.out.println("1. Reguler - Rp7.000/kg");
        System.out.println("2. Express - Rp10.000/kg");
        System.out.println("3. Sameday - Rp15.000/kg");
        System.out.print("Pilih layanan: ");
        pilihanLayanan = bacaInt(input); // [UBAH P11] sebelumnya input.nextInt()

        while (pilihanLayanan < 1 || pilihanLayanan > 3) {
            System.out.println("Pilihan layanan tidak tersedia!");
            System.out.print("Pilih layanan (1-3): ");
            pilihanLayanan = bacaInt(input); // [UBAH P11] sebelumnya input.nextInt()
        }

        // [Pertemuan 3] switch
        // [Pertemuan 9-10] Objek anak disimpan di variabel induk (Layanan)
        switch (pilihanLayanan) {
            case 1:
                layanan = new Reguler();
                break;
            case 2:
                layanan = new Express();
                break;
            case 3:                                      // [PERBAIKAN] sebelumnya default
                layanan = new Sameday();
                break;
            default:                                     // [PERBAIKAN] kalau tidak ada yang cocok
                System.out.println("Pilihan layanan tidak tersedia!");
                return;                                  // keluar dari main, program berhenti
        }

        // [Pertemuan 6] Mengisi data lewat setter (encapsulation)
        laundry.setNamapelanggan(nama);
        laundry.setNohp(noTelp);
        laundry.setBeratpakaian(berat);
        laundry.setNamalayanan(layanan.getNamaLayanan());
        laundry.setHargaperkg(layanan.getHargaPerKg());

        // [Pertemuan 4] Memanggil fungsi yang mengembalikan nilai
        totalBiaya = laundry.hitungtotal();

        // [Pertemuan 3 + 4] if, lalu fungsi dengan parameter (totalBiaya)
        if (totalBiaya > 50000) {
            diskon = laundry.hitungdiskon(totalBiaya);
        }

        // [Pertemuan 2] Ekspresi aritmatika
        totalBayar = totalBiaya - diskon;

        // Menampilkan struk
        System.out.println("\n========== STRUK LAUNDRY ==========");
        System.out.println("Nama Pelanggan : " + laundry.getNamapelanggan()); 
        System.out.println("No Telephone   : " + laundry.getNohp());
        // [Pertemuan 2] printf: %.1f = desimal 1 angka di belakang koma, \n = baris baru
        System.out.printf("Berat Cucian   : %.1f Kg\n", laundry.getBeratpakaian());
        System.out.println("\nDaftar Pakaian:");
        System.out.print(daftarPakaian);
        System.out.println("\nLayanan        : " + laundry.getNamalayanan());
        // [Pertemuan 10] Polymorphism: getEstimasi() beda hasil untuk tiap layanan
        System.out.println("Estimasi       : " + layanan.getEstimasi());
        // [Pertemuan 2] printf: %.0f = bilangan tanpa desimal
        System.out.printf("Harga per Kg   : Rp%.0f\n", laundry.getHargaperkg());
        System.out.println("Total Biaya    : Rp" + totalBiaya);
        if (diskon > 0) {
            System.out.println("Selamat, Anda mendapatkan diskon 10%!");
        } else {
            System.out.println("Belum memenuhi syarat diskon.");
        }
        System.out.println("Diskon         : Rp" + diskon);
        System.out.println("Total Bayar    : Rp" + totalBayar);
        System.out.println("===================================");
        System.out.println("Terima kasih telah menggunakan jasa kami!");

        // [Pertemuan 4 + 7] Mengubah static variable dan memanggil fungsi void
        jumlahTransaksi++;
        tampilJumlahTransaksi();

        input.close();

        // [Pertemuan 7] Setelah main selesai, objek di heap tidak ditunjuk lagi
        // dan dibersihkan otomatis oleh Garbage Collector
    }
}