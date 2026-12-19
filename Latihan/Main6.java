package Latihan;

import java.util.Scanner;
import java.util.InputMismatchException;

public class Main6{

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        try {

            System.out.println("1. Mobil");
            System.out.println("2. Motor");

            System.out.print("Pilih kendaraan: ");
            int pilihan = input.nextInt();

            Kendaraan kendaraan;

            if (pilihan == 1) {

                kendaraan = new Mobil();
                kendaraan.hitungServis();

            } else if (pilihan == 2) {

                kendaraan = new Motor();
                kendaraan.hitungServis();

            } else {

                System.out.println("Pilihan kendaraan tidak tersedia.");

            }

        } catch (InputMismatchException e) {

            System.out.println("Terjadi kesalahan!");
            System.out.println("Input harus berupa angka.");

        } finally {

            System.out.println("Program selesai dijalankan.");

        }

        input.close();
    }
}
