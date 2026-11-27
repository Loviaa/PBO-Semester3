
import java.util.Scanner;

// CLASS UNTUK ENCAPSULATION
class Laundry {

    // Atribut private
    private String namapelanggan;
    private String noTelepon;
    private String namalayanan;
    private double hargaperkg;
    private double beratpakaian;

    // Setter dan Getter Nama Pelanggan
    public void setNamaPelanggan(String nama) {
        namapelanggan = nama;
    }

    public String getNamaPelanggan() {
        return namapelanggan;
    }

    // Setter dan Getter Nomor Telepon
    public void setNoTelepon(String telepon) {
        noTelepon = telepon;
    }

    public String getNoTelepon() {
        return noTelepon;
    }

    // Menentukan layanan dan harga
    public void setLayanan(int pilihan) {
        switch (pilihan) {
            case 1:
                namalayanan = "Regular";
                hargaperkg = 7000;
                break;
            case 2:
                namalayanan = "Express";
                hargaperkg = 10000;
                break;
            case 3:
                namalayanan = "Sameday";
                hargaperkg = 15000;
                break;
            default:
                namalayanan = "Tidak Tersedia";
                hargaperkg = 0;
        }
    }

    public String getNamaLayanan() {
        return namalayanan;
    }

    public double getHargaPerKg() {
        return hargaperkg;
    }

    // Setter dan Getter Berat Pakaian
    public void setBeratPakaian(double berat) {
        if (berat > 0) {
            beratpakaian = berat;
        } else {
            beratpakaian = 0;
        }
    }

    public double getBeratPakaian() {
        return beratpakaian;
    }

    // Menghitung total biaya
    public double hitungtotal() {
        return beratpakaian * hargaperkg;
    }
}

// CLASS UTAMA
public class Laundry52 {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        // Membuat object Laundry
        Laundry transaksi = new Laundry();

        String namapelanggan, noTelepon;
        double beratpakaian;
        int pilihlayanan;

        System.out.println("=====================================");
        System.out.println("           PROGRAM LAUNDRY           ");
        System.out.println("=====================================");

        System.out.print("Nama Pelanggan : ");
        namapelanggan = input.nextLine();

        System.out.print("Nomor Telepon  : ");
        noTelepon = input.nextLine();

        // Mengisi data melalui Setter
        transaksi.setNamaPelanggan(namapelanggan);
        transaksi.setNoTelepon(noTelepon);

        System.out.println("\nPilih Jenis Layanan (1-3): ");
        System.out.println("-----------------------------");
        System.out.println("1. Layanan Regular - 7000/Kg");
        System.out.println("2. Layanan Express - 10000/Kg");
        System.out.println("3. Layanan Sameday - 15000/Kg");

        System.out.print("Pilih Jenis Layanan (1-3): ");
        pilihlayanan = input.nextInt();

        transaksi.setLayanan(pilihlayanan);

        if (transaksi.getHargaPerKg() > 0) {

            System.out.print("Masukkan berat pakaian (Kg): ");
            beratpakaian = input.nextDouble();

            transaksi.setBeratPakaian(beratpakaian);

            if (transaksi.getBeratPakaian() > 0) {

                System.out.println("==============================");
                System.out.println("         STRUK LAUNDRY        ");
                System.out.println("==============================");
                System.out.println("Nama Pelanggan : " + transaksi.getNamaPelanggan());
                System.out.println("Nomor Telepon  : " + transaksi.getNoTelepon());
                System.out.println("Jenis Layanan  : " + transaksi.getNamaLayanan());
                System.out.println("Berat Pakaian  : " + transaksi.getBeratPakaian() + " Kg");
                System.out.println("Harga per Kg   : Rp. " + transaksi.getHargaPerKg());
                System.out.println("------------------------------");
                System.out.println("Total Biaya    : Rp. " + transaksi.hitungtotal());
                System.out.println("==============================");
                System.out.println("Terima kasih telah menggunakan layanan kami!");

            } else {
                System.out.println("Berat pakaian harus lebih dari 0!");
            }

        } else {
            System.out.println("Layanan tidak tersedia!");
        }

        input.close();
    }
}
