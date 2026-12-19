package Pertemuan12;

import java.util.Scanner;
import java.util.InputMismatchException;

public class Main1 {
        public static void main(String[] args) {
        
        Scanner input = new Scanner (System.in);

        try {
        System.out.println("===========");    
        System.out.println("Pilih Hewan");
        System.out.println("===========");
        System.out.println("1. Kucing");
        System.out.println("2. Anjing");
        System.out.print("piih 1-2 : ");
        int pilihan  = input.nextInt();

        Hewan hewan;

        if (pilihan == 1){
            hewan = new Kucing();
            System.out.println("Hewan yang dipilih : kucing");
            System.out.print("Suara Hewan : ");
            hewan.suara();
        } 
            else if (pilihan == 2){
            hewan = new Anjing();
            System.out.println("Hewan yang dipilih : Anjing");
            System.out.print("Suara Hewan : ");
            hewan.suara();
        }
            else {
            System.out.println("pilihan Hewan tidak tersedia");
        }

        } catch (InputMismatchException e){
            System.out.println("Terjadi kesalahan!");
            System.out.println("Input harus berupa angka");
        }
    }
}
