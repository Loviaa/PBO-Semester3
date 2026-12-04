import java.util.Scanner;

public class Laundry54 {

    static double hitungtotal(double hargaperkg, double beratpakaian) {
        return hargaperkg * beratpakaian;
    }

    static double hitungdiskon(double totalbiaya) {
        return totalbiaya * 0.10;
    }

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        String namapelanggan, nohp, namalayanan;
        double hargaperkg, beratpakaian, totalbiaya, diskon, totalbayar;
        int pilihlayanan;

        System.out.println("==============================");
        System.out.println("        Program Laundry       ");
        System.out.println("==============================");

        System.out.print("Nama Pelanggan : ");
        namapelanggan = input.nextLine();

        System.out.print("No Telephone   : ");
        nohp = input.nextLine();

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
                namalayanan = "Reguler";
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
                namalayanan = "Tidak tersedia";
                hargaperkg = 0;
                System.out.println("Layanan tidak tersedia");
        }

        if (hargaperkg > 0) {

            System.out.print("Masukkan Berat Pakaian (Kg) : ");
            beratpakaian = input.nextDouble();

            if (beratpakaian > 0) {

                totalbiaya = hitungtotal(hargaperkg, beratpakaian);

                // Pengecekan diskon
                if (totalbiaya > 50000) {
                    diskon = hitungdiskon(totalbiaya);
                } else {
                    diskon = 0;
                }

                // Menghitung total setelah diskon
                totalbayar = totalbiaya - diskon;

                // Menampilkan struk laundry
                System.out.println("==============================");
                System.out.println("         Struk Laundry        ");
                System.out.println("==============================");
                System.out.println("Nama Pelanggan : " + namapelanggan);
                System.out.println("No Telephone   : " + nohp);
                System.out.println("Layanan        : " + namalayanan);
                System.out.println("Berat Pakaian  : " + beratpakaian + " Kg");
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

            } else {
                System.out.println("Berat Pakaian harus lebih dari 0");
            }
        }
    }
}


















int stok = 10;
int jumlah = 15;

if (jumlah <= stok) {
    stok = stok - jumlah;
    System.out.println("Pembelian berhasil");
} else {
    System.out.println("Stok tidak cukup");
}

System.out.println("Sisa stok: " + stok);
private int stok = 10;

public void setStok(int stok) {
    if (stok >= 0) {
        this.stok = stok;
    } else {
        System.out.println("Stok tidak boleh minus");
    }
}