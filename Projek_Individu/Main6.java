package Projek_Individu;
import java.util.Scanner;
//Pertemuan 6 (Encapsulation)

public class Main6 {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        // buat object 
        Laundry6 laundry = new Laundry6();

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

                        // hitung total biaya
                        totalbiaya = laundry.hitungtotal();

                        // cek diskon
                        if (totalbiaya > 50000) {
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
                        System.out.println(
                                "Terimakasih telah memakai layanan kami");

                    }   else {
                        System.out.println("Berat Pakaian harus lebih dari 0");
                        }
                }
    }
}
