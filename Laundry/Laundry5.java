import java.util.Scanner;

public class Laundry5 {
static double hitungtotal (double beratpakaian, double hargaperkg){
    return beratpakaian *  hargaperkg;
}
public static void main (String[]args){
    Scanner input = new Scanner (System.in);

    String namapelanggan, noTelepon, namalayanan;
    double totalbiaya, hargaperkg, beratpakaian;
    int pilihlayanan;

    System.out.println("=====================================");
    System.out.println("            Program Laundry          ");
    System.out.println("=====================================");

    System.out.print("Nama pelanggan : ");
    namapelanggan = input.nextLine();
    System.out.print("Nomer Telepon  : ");
    noTelepon = input.nextLine();

    
    System.out.println("Pilih Jenis Layanan (1-3): ");
    System.out.println("-----------------------------");
    System.out.println("1. Layanan Regular - 7000/Kg");
    System.out.println("2. Layanan Express - 10000/kg");
    System.out.println("3. Layanan Sameday - 15000/kg");

    System.out.print("Pilih Jenis layanan (1-3): ");
    pilihlayanan = input.nextInt();

    switch (pilihlayanan) {
        case 1 : 
            namalayanan = "Regular"; 
            hargaperkg  =  7000;
            break;
        case 2 : 
            namalayanan = "Express";
            hargaperkg  = 10000;
            break;
        case 3 :
            namalayanan = "Sameday";
            hargaperkg = 15000;
            break;
        default :
            namalayanan = "Tidak Tersedia";
            hargaperkg  = 0;
            System.out.println("Layanan tidak tersedia");
    }   

        if (hargaperkg > 0 ){
                System.out.print("Masukkan berat pakaian (kg) : ");
                beratpakaian = input.nextDouble();

                if ( beratpakaian > 0 ){
                    totalbiaya = hitungtotal (beratpakaian, hargaperkg);
                    System.out.println("Total Biaya = Rp. "+ totalbiaya);

                    System.out.println("==============================");
                    System.out.println("        STRUCT LAUNDRY        ");
                    System.out.println("==============================");
                    System.out.println("Nama Pelanggan    : " + namapelanggan );
                    System.out.println("Nomor Telepon     : " + noTelepon );
                    System.out.println("Jenis Layanan     : " + pilihlayanan);
                    System.out.println("Berat pakaian     : " + beratpakaian + " Kg");
                    System.out.println("Harga per Kg      : " + hargaperkg);
                    System.out.println("===============================");
                    System.out.println("Total Harga : Rp. " + totalbiaya );
                    System.out.println("Terimkasih telah menggunakan layana kami");


                } 
                else {
                    System.out.println("Berat pakaian haarus lebih dari 0");
                }
        }
    }
}
