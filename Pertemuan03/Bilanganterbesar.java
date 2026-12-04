package Pertemuan03;
import java.util.Scanner;

public class Bilanganterbesar {
    public static void main (String [] args){
        Scanner input = new Scanner (System.in);

        int Bilangan1, Bilangan2;

        System.out.println("=================");
        System.out.println("BILANGAN TERBESAR");
        System.out.println("=================");

        System.out.print("Masukkan Bilangan 1 : ");
        Bilangan1 = input.nextInt();

        System.out.print("Masukkan Bilangan 2 : ");
        Bilangan2 = input.nextInt();

        if (Bilangan1 > Bilangan2){
            System.out.print("Bilangan terbesar adalah " + Bilangan1);
        }
        else if (Bilangan1 > Bilangan2){
            System.out.print("Bilangan terbesar adalah"+ Bilangan2);
        }
        else {
            System.out.print("kedua bilangan sama besar ");
        }
    }
    
}
