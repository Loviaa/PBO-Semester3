package Projek_Individu;
import java.util.Scanner; //program bisa nerima input

public class Main9 {
    // Pertemuan 7: static variable ,  (static - manggilnya langsung di main tanpa buat objek baru)
    static int jumlahTransaksi = 0; //variable milik class, 0 karena belum ada transaksi 

    // Pertemuan 7: static method
    static void tampilJumlahTransaksi() {
        System.out.println("Total transaksi berhasil : " + jumlahTransaksi);
    }
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in); //buat baca input pengguna

        // Pertemuan 7: membuat objek Laundry7
        Laundry7 laundry = new Laundry7(); //mau pake method di class dia

        // Deklarasi variabel
        String nama, noTelp;
        String daftarPakaian = "";
        String warna = "";
        String namaLayanan, estimasi;

        double berat;
        double totalBiaya, diskon = 0, totalBayar;
        double hargaPerKg;

        int pilihanPakaian, pilihanWarna;
        int jumlah, pilihanLayanan, tambah;
        int nomor = 1; // memberikan nomor urut pada daftar pakaian.

        System.out.println("===== LAUNDRY =====");

        // Input data pelanggan
        System.out.print("Nama Pelanggan : ");
        nama = input.nextLine();

        System.out.print("No Telephone : ");
        noTelp = input.nextLine();

        // Input berat cucian
        do {
            System.out.print("Berat cucian (Kg) : ");
            berat = input.nextDouble();

            if (berat <= 0) {
                System.out.println("Berat harus lebih dari 0!");
            }

        } while (berat <= 0);

        // Input daftar pakaian
        do {
            System.out.println("\nJenis Pakaian:");
            System.out.println("1. Kaos");
            System.out.println("2. Kemeja");
            System.out.println("3. Celana");
            System.out.println("4. Jeans");
            System.out.println("5. Jaket");
            System.out.println("6. Selimut");
            System.out.print("Pilih jenis (1-6): ");
            pilihanPakaian = input.nextInt();

            if (pilihanPakaian < 1 || pilihanPakaian > 6) {
                System.out.println("Pilihan tidak tersedia!");
                tambah = 1;
                continue;
            }

            // Input warna (Jeans tidak perlu warna)
            warna = "-";

            if (pilihanPakaian != 4) {
                System.out.println("\nKategori warna:");
                System.out.println("1. Putih");
                System.out.println("2. Warna lain");
                System.out.print("Pilih kategori warna: ");
                pilihanWarna = input.nextInt();

                while (pilihanWarna < 1 || pilihanWarna > 2) {
                    System.out.println("Pilihan warna tidak tersedia!");
                    System.out.print("Pilih kategori warna: ");
                    pilihanWarna = input.nextInt();
                }

                if (pilihanWarna == 1) {
                    warna = "Putih";
                } else {
                    System.out.print("Masukkan warna pakaian: ");
                    warna = input.next();
                }
            } else {
                pilihanWarna = 0;
            }

            // Input jumlah pakaian
            System.out.print("Jumlah (pcs): ");
            jumlah = input.nextInt();

            while (jumlah <= 0) {
                System.out.println("Jumlah harus lebih dari 0!");
                System.out.print("Jumlah (pcs): ");
                jumlah = input.nextInt();
            } //diulang sampe kondisinya bener 

            // Pertemuan 8 dan 9: inheritance
            // Objek dibuat menggunakan tipe class anak masing-masing
            switch (pilihanPakaian) {

                case 1: {
                    Kaos kaos = new Kaos(warna);

                    daftarPakaian += nomor + ". " + kaos.getJenis()
                            + " (" + jumlah + " pcs)\n";
                    daftarPakaian += "   Warna : " + kaos.getWarna() + "\n";
                    break;
                }

                //+= menambahkan isi baru ke variabel yang sudah ada.
                

                case 2: {
                    Kemeja kemeja = new Kemeja(warna);

                    daftarPakaian += nomor + ". " + kemeja.getJenis()
                            + " (" + jumlah + " pcs)\n";
                    daftarPakaian += "   Warna : " + kemeja.getWarna() + "\n";
                    break;
                }

                case 3: {
                    Celana celana = new Celana(warna);

                    daftarPakaian += nomor + ". " + celana.getJenis()
                            + " (" + jumlah + " pcs)\n";
                    daftarPakaian += "   Warna : " + celana.getWarna() + "\n";
                    break;
                }

                case 4: {
                    Jeans jeans = new Jeans();

                    daftarPakaian += nomor + ". " + jeans.getJenis()
                            + " (" + jumlah + " pcs)\n";
                    daftarPakaian += "   Catatan : Dicuci dalam keadaan terbalik\n";
                    break;
                }

                case 5: {
                    Jaket jaket = new Jaket(warna);

                    daftarPakaian += nomor + ". " + jaket.getJenis()
                            + " (" + jumlah + " pcs)\n";
                    daftarPakaian += "   Warna : " + jaket.getWarna() + "\n";
                    break;
                }

                case 6: {
                    Selimut selimut = new Selimut(warna);

                    daftarPakaian += nomor + ". " + selimut.getJenis()
                            + " (" + jumlah + " pcs)\n";
                    daftarPakaian += "   Warna : " + selimut.getWarna() + "\n";
                    break;
                }
            }

            // Catatan khusus untuk pakaian putih
            if (pilihanPakaian != 4 && pilihanWarna == 1) {
                daftarPakaian += "   Catatan : Dicuci terpisah dari pakaian berwarna\n";
            }           

            nomor++;

            System.out.println("\nPakaian berhasil ditambahkan!");
            System.out.println("Tambah pakaian lagi?");
            System.out.println("1. Ya");
            System.out.println("2. Tidak");
            System.out.print("Pilih: ");
            tambah = input.nextInt();

            while (tambah < 1 || tambah > 2) {
                System.out.println("Pilihan tidak tersedia!");
                System.out.print("Pilih 1 atau 2: ");
                tambah = input.nextInt();
            }

        } while (tambah == 1);

        // Memilih layanan
        System.out.println("\nPilih Layanan:");
        System.out.println("1. Reguler - Rp7.000/kg");
        System.out.println("2. Express - Rp10.000/kg");
        System.out.println("3. Sameday - Rp15.000/kg");
        System.out.print("Pilih layanan: ");
        pilihanLayanan = input.nextInt();

        while (pilihanLayanan < 1 || pilihanLayanan > 3) {
            System.out.println("Pilihan layanan tidak tersedia!");
            System.out.print("Pilih layanan (1-3): ");
            pilihanLayanan = input.nextInt();
        }

        // Pertemuan 8 dan 9: inheritance
        // Menggunakan objek class anak secara langsung
        switch (pilihanLayanan) {
            case 1: {
                Reguler reguler = new Reguler();

                namaLayanan = reguler.getNamaLayanan();
                hargaPerKg = reguler.getHargaPerKg();
                estimasi = reguler.getEstimasi();
                break;
            }

            case 2: {
                Express express = new Express();

                namaLayanan = express.getNamaLayanan();
                hargaPerKg = express.getHargaPerKg();
                estimasi = express.getEstimasi();
                break;
            }

            default: {
                Sameday sameday = new Sameday();

                namaLayanan = sameday.getNamaLayanan();
                hargaPerKg = sameday.getHargaPerKg();
                estimasi = sameday.getEstimasi();
                break;
            }
        }
        // Mengisi data ke objek Laundry7
        laundry.setNamapelanggan(nama);
        laundry.setNohp(noTelp);
        laundry.setBeratpakaian(berat);
        laundry.setNamalayanan(namaLayanan);
        laundry.setHargaperkg(hargaPerKg);

        // Menghitung biaya
        totalBiaya = laundry.hitungtotal();

        if (totalBiaya > 50000) {
            diskon = laundry.hitungdiskon(totalBiaya);
        }

        totalBayar = totalBiaya - diskon;

        // Menampilkan struk
        System.out.println("\n========== STRUK LAUNDRY ==========");
        System.out.println("Nama Pelanggan : " + laundry.getNamapelanggan()); //data pelanggan sebelumnya disimpan lwt setter.
        System.out.println("No Telephone   : " + laundry.getNohp());
        System.out.println("Berat Cucian   : " + laundry.getBeratpakaian() + " Kg");

        System.out.println("\nDaftar Pakaian:");
        System.out.print(daftarPakaian);

        System.out.println("\nLayanan        : " + laundry.getNamalayanan());
        System.out.println("Estimasi       : " + estimasi);
        System.out.println("Harga per Kg   : Rp" + laundry.getHargaperkg());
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

        // Pertemuan 7: mengubah static variable dan memanggil static method
        jumlahTransaksi++;
        tampilJumlahTransaksi();

        input.close();
    }
}