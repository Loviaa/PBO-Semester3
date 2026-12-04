package Pertemuan02;
import java.util.Scanner;

public class luastrapesium {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        double sisiA, sisiB, tinggi, luas;

        System.out.println("==============");
        System.out.println("LUAS TRAPESIUM");
        System.out.println("==============");

        System.out.print("Masukkan sisi A : ");
        sisiA = input.nextDouble();

        System.out.print("Masukkan sisi B : ");
        sisiB = input.nextDouble();

        System.out.print("Masukkan Tinggi : ");
        tinggi = input.nextDouble();

        luas = (sisiA + sisiB) * tinggi / 2;

        System.out.print("Luas Trapesium : " + luas);

    }
}
