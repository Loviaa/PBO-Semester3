package Latihan;

import java.util.Scanner;
import java.util.InputMismatchException;

public class Main7 {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        try {

            System.out.println("===== SISTEM PENGIRIMAN BARANG =====");
            System.out.println("1. Pengiriman Reguler");
            System.out.println("2. Pengiriman Express");

            System.out.print("Masukkan pilihan: ");
            int pilihan = input.nextInt();

            Pengiriman kirim;

            if (pilihan == 1) {

                kirim = new Reguler();

                kirim.hitungBiaya();

            } else if (pilihan == 2) {

                kirim = new Express();

                kirim.hitungBiaya();

            } else {

                System.out.println("Pilihan pengiriman tidak tersedia.");

            }

        } catch (InputMismatchException e) {

            System.out.println("Terjadi kesalahan!");
            System.out.println("Input harus berupa angka.");

        } finally {

            System.out.println("Program selesai.");

        }

        input.close();

    }

}
