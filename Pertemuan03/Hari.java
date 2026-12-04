package Pertemuan03;
import java.util.Scanner;

public class Hari {
    public static void main(String[] args) {
        Scanner input = new Scanner (System.in);

        int kode;

        System.out.println("==============");
        System.out.println("   KODE HARI  ");
        System.out.println("==============");
        System.out.print("Masukkan kode hari (0-6) :");
        kode = input.nextInt();

        switch (kode) {
            case 0 :
                System.out.print("Hari Minggu");
                break;
            case 1 :
                System.out.print("Hari Senin");
                break;
            case 2 :
                System.out.print("Hari Selasa");
                break;
            case 3 :
                System.out.print("Hari Rabu");
                break;
            case 4 :
                System.out.print("Hari Kamis");
                break;
            case 5 :
                System.out.print("Hari Jumat");
                break;
            case 6 :
                System.out.print("Hari Sabtu");
                break;
            default :
            System.out.print("Kode yang di masukkan tidak valid");
        }   
    }
}
