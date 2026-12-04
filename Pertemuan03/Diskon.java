package Pertemuan03;
import java.util.Scanner;

public class Diskon {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("===============");
        System.out.println(" HITUNG DISKON ");
        System.out.println("===============");

        double pembelian, diskon, total;
        System.out.print("Masukkan Jumlah Pembelian : ");
        pembelian = input.nextDouble();

        if (pembelian >= 50000){
            diskon = pembelian * 20 / 100;
        }
        else if (pembelian >= 25000){
            diskon = pembelian * 10/100;
        }
        else {
            diskon = 0;
        }

        total = pembelian - diskon;

        System.out.println("Diskon Rp " + diskon);
        System.out.println("Total Pembayaran = Rp " + total );

    }
}
