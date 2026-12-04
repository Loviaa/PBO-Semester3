package Pertemuan02;
import java.util.Scanner;

public class luastabung {
    public static void main(String[] args) {
        Scanner input = new Scanner (System.in);

        double r, t, luas;

        System.out.println("==============");
        System.out.println(" LUAS TABUNG ");
        System.out.println("==============");

        System.out.println("Masukkan jarijari");
        r = input.nextDouble();

        System.out.println("Masukkan tinggi : ");
        t = input.nextDouble();

        luas = 2*Math.PI*r*(r+t);
        System.out.println("luas tabung : "+luas);
    }
}
