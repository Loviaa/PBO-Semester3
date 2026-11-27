package Projek_Individu;
import java.util.Scanner;

public class Laundry1 {
    public static void main(String[] args) {
    Scanner input = new Scanner (System.in);

        double Beratpakaian, HargaperKg, Totalbiaya;

        System.out.print("Masukkan berat pakaian (Kg) : ");
        Beratpakaian = input.nextDouble();

        System.out.print("Masukkan harga Laundry Per Kg : ");
        HargaperKg = input.nextDouble();

        Totalbiaya = Beratpakaian * HargaperKg;

        System.out.println("Berat pakaian : " + Beratpakaian + " kg");
        System.out.println("Harga per kg : Rp" + HargaperKg);
        System.out.println("Total biaya laundry : Rp" + Totalbiaya);
    }
}

