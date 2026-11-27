package Projek_Individu;
import java.util.Scanner;

public class Laundry3 {
    public static void main(String[] args) {
        Scanner input = new Scanner (System.in);

        double beratPakaian, hargaPerKg, totalBiaya;
        int Pilihlayanan;

        System.out.println("==================================");
        System.out.println("      PROGRAM LAUNDRY PAKAIAN     ");
        System.out.println("==================================");
        System.out.println("Pilihan Layanan: ");
        System.out.println("1). Layanan Regular  - 7000/Kg");
        System.out.println("2). Layanan Express  - 10000/Kg");
        System.out.println("3). Layanan Sameday  - 15000/Kg");
        System.out.println("---------------------------------");
        System.out.print("Pilih Layanan : ");
        Pilihlayanan  = input.nextInt();

        switch (Pilihlayanan){
            case 1 : 
                hargaPerKg = 7000;
                break;

            case 2 :
                hargaPerKg = 10000;
                break;

            case 3 : 
                hargaPerKg = 15000;
                break;

            default : 
                hargaPerKg = 0;
                System.out.println("Layanan tidak tersedia");
        }
            if (hargaPerKg > 0 ){
                System.out.print("Masukkan Berat pakaian (Kg) : ");
                beratPakaian = input.nextDouble();

                totalBiaya = beratPakaian * hargaPerKg; 

                System.out.println("---------------------------------");
                System.out.println("Berat pakaian : " + beratPakaian + "Kg");
                System.out.println("Harga Pakaian PerKg = Rp. " + hargaPerKg);
                System.out.println("Total Biaya = Rp. " + totalBiaya );
                System.out.println("----------------------------------");
            }
    }
}
