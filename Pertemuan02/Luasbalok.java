package Pertemuan02;
import java.util.Scanner;

public class Luasbalok {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        double panjang, lebar, tinggi, luas;

        System.out.println("===========");
        System.out.println("LUAS BALOK");
        System.out.println("===========");

        System.out.print("Masukkan panjang : ");
        panjang = input.nextDouble();

        System.out.print("Masukkan lebar : ");
        lebar = input.nextDouble();

        System.out.print("Masukkan tinggi : ");
        tinggi = input.nextDouble();

        luas = 2 * (panjang * lebar + panjang * tinggi + lebar * tinggi);

        System.out.println("Luas Permukaan Balok : " + luas);

    }
}
