
import java.util.Scanner;
public class latihan1 {
    static double hitungtotal (double beratpakaian, double hargaperkg){
        return  beratpakaian * hargaperkg;
    }
    static double hitungdiskon( double totalbiaya){
        return totalbiaya * 0.10;
    }

    public static void main(String[] args) {
    Scanner input = new Scanner (System.in);

    String namapelanggan, nohp, jenislayanan;
    int pilihlayanan; 
    double beratpakaian, hargaperkg, totalbiaya, diskon, totalbayar;

    System.out.println("Program Laundry");
    System.out.println("================");

    System.out.print("Nama Pelanggan : ");
    namapelanggan = input.nextLine();

    System.out.print("No telephone : ");
    nohp = input.nextLine();

    System.out.println("jenis layanan");
    System.out.println("1. Layanan Reguler - 7000/Kg");
    System.out.println("2. Layanan Express - 10000/Kg");
    System.out.println("3. Layanan Sameday - 15000/Kg");

    System.out.println("Pilih Layanan (1-3): ");
    pilihlayanan =  input.nextInt();

        switch (pilihlayanan){
        case 1 :
            jenislayanan = "Reguler";
            hargaperkg = 7000;
            break;

        case 2 : 
            jenislayanan = "Express";
            hargaperkg = 10000;
            break;

        case 3: 
            jenislayanan = "Sameday";
            hargaperkg = 15000;
            break;

        default : 
        jenislayanan = "Tidak tersedia";
        hargaperkg = 0;
        System.out.println("Layanan Tidak tersedia");
    }

    if (hargaperkg > 0){
        System.out.println("Masukkan Berat Pakaian (Kg) : ");
        beratpakaian = input.nextDouble ();

        if (beratpakaian > 0){
            totalbiaya = hitungtotal(beratpakaian, hargaperkg);
            System.out.println("Total Biaya : Rp. " + totalbiaya);

            if (totalbiaya > 150000){
                diskon = hitungdiskon(totalbiaya);
            }else{
                diskon = 0;
            }

            totalbayar = totalbiaya - diskon;

            System.out.println ("=====STRUK LAUNDRY====");
            System.out.println("Nama Pelanggan : " + namapelanggan);
            System.out.println("No telephone : " + nohp);
            System.out.println("Jenis layanan : " + jenislayanan);
            System.out.println("Berat Pakaian : " + beratpakaian + "Kg");
            System.out.println("Harga perKg : rp.  " + hargaperkg);
            System.out.println("Total Biaya : Rp. " + totalbiaya);
            if (totalbiaya > 150000){
                System.out.println("Selamat anda mendapatkan Diskon 10%");
            }else{
                System.out.println("Anda belum memenuhi persyaratan diskon");
            }

            System.out.println("Diskon : "  + diskon);
            System.out.println("Total Bayar : Rp. " + totalbayar);
            System.out.println("========================================");
            System.out.println("Terima kasih telah memakai layanan kami");
        } else {
            System.out.println ("Berat pakaian harus lebih dari 0!");
        } 
    }
    }
}