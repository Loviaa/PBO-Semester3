package Latihan;
import java.util.Scanner;

public class Latihan1 {
    public static void main(String[] args) {
        Scanner input = new Scanner (System.in);

        String nama;
        double nilai;

        System.out.print("Nama : ");
        nama = input.nextLine();
        
        System.out.print("nilai : ");
        nilai = input.nextDouble();

        if (nilai >= 60 ){
            System.out.println("Lulus");
        }else {
            System.out.println("tidak lulus");
        }

    }
}