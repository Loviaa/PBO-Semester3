package Pertemuan01;
import java.util.Scanner;

public class Luaspersegipanjang {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        double panjang, lebar, luas;

        System.out.println("=====================");
        System.out.println("LUAS PERSEGI PANJANG");
        System.out.println("=====================");

        System.out.print("Masukkan panjang: ");
        panjang = input.nextDouble();

        System.out.print("Masukkan lebar: ");
        lebar = input.nextDouble();

        luas = panjang * lebar;

        System.out.println("Luas persegi panjang = " + luas);
    }
}