package Pertemuan10;
import java.util.Scanner;

public class Main5 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Input data hewan
        System.out.println("=== PROGRAM DATA HEWAN ===");

        System.out.print("Nama Hewan: ");
        String nama = input.nextLine();

        System.out.print("Jenis Hewan: ");
        String jenisHewan = input.nextLine();

        System.out.print("Jenis Makanan: ");
        String jenisMakanan = input.nextLine();

        // Memilih cara bergerak
        System.out.println("===  CARA BERGERAK ===");
        System.out.println("1. Berjalan");
        System.out.println("2. Berenang");
        System.out.println("3. Terbang");

        System.out.print("Pilih (1-3): ");
        int pilihan = input.nextInt();

        // buat objek berdasarkan pilihan
        Hewan h;

        switch (pilihan) {
            case 1:
                h = new Berjalan(nama, jenisHewan, jenisMakanan); //p. buat objek 
                break;

            case 2:
                h = new Berenang(nama, jenisHewan, jenisMakanan);
                break;

            case 3:
                h = new Terbang(nama, jenisHewan, jenisMakanan);
                break;

            default:
                System.out.println("Pilihan tidak tersedia!");
                input.close();
                return;
        }
        
        //  informasi hewan
        System.out.println("=== INFORMASI HEWAN ===");
        h.infoHewan();
    }
}
