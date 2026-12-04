package Pertemuan03;
import java.util.Scanner;

public class GanjilGenap {
    public static void main(String[] args) {
        Scanner input = new Scanner (System.in);

        System.out.println("=======================");
        System.out.println("BILANGAN GANJIL & GENAP");
        System.out.println("=======================");

        int Bilangan;
        System.out.print("Masukkan bilangan : ");
        Bilangan = input.nextInt();

        if (Bilangan %2 == 0){
            System.out.print("Bilangan " + Bilangan + " adalah Genap");
        }
        else if (Bilangan %2 == 1){
            System.out.print("Bilangan " + Bilangan + "adalah Ganjil");
        }
    }
}
