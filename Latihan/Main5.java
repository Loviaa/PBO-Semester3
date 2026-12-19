package Latihan;
    
import java.util.Scanner;
import java.util.InputMismatchException;

public class Main5 {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        try {

            System.out.println("1. Transfer");
            System.out.println("2. E-Wallet");

            System.out.print("Pilih pembayaran: ");
            int pilihan = input.nextInt();

            pembayaran bayar;

            if (pilihan == 1) {

                bayar = new transfer();
                System.out.println("Metode: Transfer");
                bayar.prosesPembayaran();

            } else if (pilihan == 2) {

                bayar = new EWallet();
                System.out.println("Metode: E-Wallet");
                bayar.prosesPembayaran();

            } else {

                System.out.println("Pilihan pembayaran tidak tersedia.");

            }

        } catch (InputMismatchException e) {

            System.out.println("Terjadi kesalahan!");
            System.out.println("Input harus berupa angka.");

        }

        input.close();
    }
}