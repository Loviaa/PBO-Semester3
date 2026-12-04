package Pertemuan02;
import java.util.Scanner;
public class kelilinglingkaran {
    
    public static void main(String[] args) {
        Scanner input =  new Scanner (System.in);

        double jarijari, keliling;

        System.out.println("==============");
        System.out.println("LUAS SEGITIGA");
        System.out.println("==============");

        System.out.println("Masukkan jarijari : ");
        jarijari = input.nextDouble();

        keliling = 2*Math.PI*jarijari;
        System.out.print("keliling lingkaran : "+keliling);
    }
}
