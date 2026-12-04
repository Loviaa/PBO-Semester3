package Pertemuan04;
import java.util.Scanner;
//Materi : Function & Parameter

public class Laundry4 {

    //fungsi untuk menghitung biaya total  (Pertemuan 4 )
    static double hitungtotal(double beratpakaian, double hargaperKg){
        return beratpakaian * hargaperKg;     //Mengembalikkan nilai 
    }

    public static void main(String[] args) {
        Scanner input = new Scanner (System.in);

        String namapelanggan;
        double totalbiaya, hargaperKg, beratpakaian;
        int pilihlayanan;

        System.out.println("===========================");
        System.out.println("      PROGRAM LAUNDRY      ");
        System.out.println("===========================");

        System.out.print("Nama Pelanggan : ");
        namapelanggan = input.nextLine();

        System.out.println("Pilih jenis Layanan : ");
        System.out.println("------------------------------ ");
        System.out.println("1). Layanan Regular  - 7000/Kg ");
        System.out.println("2). Layanan Express  - 10000/Kg ");
        System.out.println("3). Layanan Sameday  - 15000/Kg ");
        System.out.println("------------------------------- ");

        System.out.print("Pilih Layanan : ");
        pilihlayanan = input.nextInt();

        //(materi Pertemuan 3)
        switch (pilihlayanan){       
            case 1 :
                hargaperKg = 7000;
                break;

            case 2 :
                hargaperKg = 10000;
                break;

            case 3 :
                hargaperKg = 15000;
                break;

            default :
                hargaperKg = 0;
                System.out.println("Layanan Tidak Tersedia");
        }
                if (hargaperKg > 0 ){
                System.out.print("Masukkan berat Pakaian (Kg) : ");
                beratpakaian = input.nextDouble();

                totalbiaya =  hitungtotal( beratpakaian, hargaperKg); 

                System.out.println("==================================");
                System.out.println("Nama Pelanggan : " + namapelanggan );
                System.out.println("Berat Pakaian  : " + beratpakaian + "kg");
                System.out.println("Harga Per Kg = Rp. " + hargaperKg);
                System.out.println("Total Biaya Laundry = Rp. " + totalbiaya);
                System.out.println("==================================");
            }
    }
}
