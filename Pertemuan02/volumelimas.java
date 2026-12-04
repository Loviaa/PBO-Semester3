package Pertemuan02;
import java.util.Scanner;

public class volumelimas {
    
    public static void main(String[] args) {
        Scanner input = new Scanner (System.in);

        double sisi, tinggi, volume;

        System.out.println("==============");
        System.out.println(" VOLUME LIMAS ");
        System.out.println("==============");

        System.out.print("Masukkan Luas alas : ");
        sisi = input.nextDouble();

        System.out.print("Masukkan tinggi : ");
        tinggi = input.nextDouble();
    
        volume = 1.0/3.0 * sisi*sisi*tinggi;
        System.out.print("volume limas : " + volume);

    }
}
