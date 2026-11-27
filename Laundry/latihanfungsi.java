import java.util.Scanner;
public class latihanfungsi {
    static double hitungtotal (double beratpakaian, double hargaperkg){
        return  beratpakaian * hargaperkg;
    }
    static double hitungdiskon( double totalbiaya){
        return totalbiaya * 0.10;
    }
    static void judul (){
        System.out.println("Program Laundry");
        System.out.println("================");
    }
    static String nama (Scanner input){
        System.out.print("Nama Pelanggan : ");
        return input.nextLine();
    }
    static String hp (Scanner input){
        System.out.print("No. Telephone : ");
        return input.nextLine();
    }
    static void jenlan (){
        System.out.println("jenis layanan");
        System.out.println("1. Layanan Reguler - 7000/Kg");
        System.out.println("2. Layanan Express - 10000/Kg");
        System.out.println("3. Layanan Sameday - 15000/Kg");
    }
    static int pilyan (Scanner input){
        System.out.print("pilih layanan   : ");
        return input.nextInt();
    }
    static String namalayanan (int pilihlayanan){
        String jenislayanan;

        switch (pilihlayanan){
        case 1 :
            jenislayanan = "Reguler";
            break;

        case 2 : 
            jenislayanan = "Express";
            break;

        case 3: 
            jenislayanan = "Sameday";
            break;

        default : 
        jenislayanan = "Tidak tersedia";
        System.out.println("Layanan Tidak tersedia");
        }
        return jenislayanan;
    }

    static double harga (int pilihlayanan){
        double hargaperkg;
        
switch (pilihlayanan){
        case 1 :
            hargaperkg = 7000;
            break;

        case 2 : 
            hargaperkg = 10000;
            break;

        case 3: 
            hargaperkg = 15000;
            break;

        default : 
        hargaperkg = 0;
        System.out.println("Layanan Tidak tersedia");
    }
        return hargaperkg;
}
    static void tampilstruck (String namapelanggan, String jenislayanan, String nohp,
        double beratpakaian, double hargaperkg, double totalbiaya, double diskon, double totalbayar, int pilihlayanan){

            System.out.println ("=====STRUK LAUNDRY====");
            System.out.println("Nama Pelanggan : " + namapelanggan);
            System.out.println("No telephone : " + nohp);
            System.out.println("Jenis layanan : " + jenislayanan);
            System.out.println("Berat Pakaian : " + beratpakaian + "Kg");
            System.out.println("Harga perKg : rp.  " + hargaperkg);
            System.out.println("Total Biaya : Rp. " + totalbiaya);
            System.out.println("Diskon : "  + diskon);
            System.out.println("Total Bayar : Rp. " + totalbayar);
            System.out.println("========================================");
            System.out.println("Terima kasih telah memakai layanan kami");
    }       

    static void transaksi (Scanner input, double hargaperkg, double beratpakaian, double totalbiaya,  double diskon, double taotalbayar){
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

                    double totalbayar = totalbiaya - diskon;
                    tampilstruck(null, null, null, beratpakaian, hargaperkg, totalbiaya, diskon, taotalbayar, 0);

                    if (totalbiaya > 150000){
                        System.out.println("Selamat anda mendapatkan Diskon 10%");
                    }
                    else{
                    System.out.println("Anda belum memenuhi persyaratan diskon");
                    }
        
                }
                else {
                    System.out.println ("Berat pakaian harus lebih dari 0!");
                }
        } 

    }


    public static void main(String[] args) {
    Scanner input = new Scanner (System.in);

    String namapelanggan, nohp, jenislayanan;
    int pilihlayanan; 
    double beratpakaian, hargaperkg, totalbiaya, diskon, totalbayar;

    judul();

    namapelanggan = nama(input);
    nohp = hp(input);

    jenlan();

    pilihlayanan = pilyan (input);
    
    jenislayanan  = namalayanan (pilihlayanan);

    hargaperkg = harga(pilihlayanan);
    transaksi(input, hargaperkg, beratpakaian, totalbiaya, diskon, totalbayar);

    totalbayar = tampilstruck (namapelanggan, jenislayanan, nohp, beratpakaian, hargaperkg, totalbiaya, diskon, totalbayar, pilihlayanan);
 
    }
}