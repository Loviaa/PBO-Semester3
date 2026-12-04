package Pertemuan01;
import java.util.Scanner;

public class Kelilinglingkaran{
    public static void main (String[]args){
        Scanner input = new Scanner (System.in);

        double jarijari, keliling;

        System.out.println("==================");
        System.out.println("KELILING LINGKARAN");
        System.out.println("==================");

        System.out.print("Masukkan jari-jari : ");
        jarijari = input.nextDouble();

        keliling = 2*Math.PI * jarijari;
        System.out.print("Keliling lingkaran : "+ keliling);
    }
}