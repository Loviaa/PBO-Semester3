import java.util.Scanner;

public class Laundry51 {

    static void Tampiljudul (){
                System.out.println("=======================");
                System.out.println("    Program Laundry    ");
                System.out.println("=======================");
                }
    
    static String inputnama(Scanner input){
        System.out.print("Nama pelanggan : ");
        return input.nextLine();
    }

    static String nohp(Scanner input){
        System.out.print("No telepon : ");
        return input.nextLine();
    }

    static int pilihlayanan (Scanner input){
        System.out.print("pilih layanan (1-3) : ");
        return input.nextInt();
    }
    static void jenislayanan(){
        System.out.println("------------------------ ");
        System.out.println("     Pilih Layanan       ");
        System.out.println("-------------------------");
        System.out.println("1. Layanan Reguler - 7000/Kg");
        System.out.println("2. Layanan Express - 1000/Kg");
        System.out.println("3. Layanan Sameday - 15000/kg");
    }

    static String Namalayanan (int pilihlayanan){
            String Namalayanan; 
            switch (pilihlayanan) {
        case 1 : 
            Namalayanan = "Regular"; 
            break;
        case 2 : 
            Namalayanan = "Express";
            break;
        case 3 :
            Namalayanan = "Sameday";
            break;
        default :
            Namalayanan = "Tidak Tersedia";
            System.out.println("Layanan tidak tersedia");
    }   return Namalayanan;
    }

    static double pilihharga(int pilihlayanan){
        double hargaperkg;
        switch (pilihlayanan) {
        case 1 : 
            hargaperkg  =  7000;
            break;
        case 2 : 
            hargaperkg  = 10000;
            break;
        case 3 :
            hargaperkg = 15000;
            break;
        default :
            hargaperkg  = 0;
            System.out.println("Layanan tidak tersedia");
    }   return hargaperkg; 
    }

    static double hitungtotal (double hargaperkg, double beratpakaian){
                return hargaperkg * beratpakaian ;
    }

    static void Tampilkanstruck(String Namapelanggan, String Notelepon, String Namalayanan, double beratpakaian, double hargaperkg, double totalbiaya){
            System.out.println("==============================");
                System.out.println("        STRUCK PEMBAYARAN     ");
                System.out.println("==============================");
                System.out.println("Nama Pelanggan : " + Namapelanggan);
                System.out.println("No Handphone   : " + Notelepon);
                System.out.println("Layanan        : " + Namalayanan);
                System.out.println("Berat Pakaian  : " + beratpakaian + "Kg");
                System.out.println("Harga perkg    : Rp." + hargaperkg);
                System.out.println("----------------------------------");
                System.out.println("Total Biaya    : Rp. " + totalbiaya);
                System.out.println("Terimkasih telah menggunakan layana kami");
    }

    static void prosesTransaksi(
        Scanner input,
        String Namapelanggan,
        String Notelepon,
        String Namalayanan,
        double hargaperkg) {

    double beratpakaian, totalbiaya;

    if (hargaperkg > 0) {

        System.out.print("Masukkan berat pakaian (Kg): ");
        beratpakaian = input.nextDouble();

        if (beratpakaian > 0) {

            totalbiaya = hitungtotal(hargaperkg, beratpakaian);

            Tampilkanstruck(Namapelanggan, Notelepon, Namalayanan,
                            beratpakaian, hargaperkg, totalbiaya);

        } else {
            System.out.println("Berat pakaian harus lebih dari 0");
        }

    } else {
        System.out.println("Layanan tidak tersedia!");
    }
}
    public static void main(String[] args) {
        Scanner input = new Scanner (System.in);

        String Namapelanggan, Notelepon, Namalayanan;
        double totalbiaya, hargaperkg, beratpakaian;
        int pilihlayanan;

        Tampiljudul ();

        Namapelanggan = inputnama(input);
        Notelepon = nohp (input);

        jenislayanan();

        pilihlayanan = pilihlayanan (input);

        Namalayanan = Namalayanan(pilihlayanan);
        hargaperkg  = pilihharga(pilihlayanan);

        prosesTransaksi(
        input,
        Namapelanggan,
        Notelepon,
        Namalayanan,
        hargaperkg);

    }
}


