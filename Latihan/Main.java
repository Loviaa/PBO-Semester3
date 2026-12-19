package Latihan;

import java.util.InputMismatchException;
import java.util.Scanner;

class SaldoTidakCukupException extends Exception {
    SaldoTidakCukupException(String pesan) {
        super(pesan);
    }
}

class Rekening {
    private String nama;
    private double saldo;

    Rekening(String nama, double saldoAwal) {
        this.nama = nama;
        this.saldo = saldoAwal;
    }

    String getNama() {
        return nama;
    }

    double getSaldo() {
        return saldo;
    }

    void setor(double jumlah) {
        if (jumlah <= 0) {
            throw new IllegalArgumentException("Jumlah setor harus lebih dari 0.");
        }
        saldo += jumlah;
    }

    void tarik(double jumlah) throws SaldoTidakCukupException {
        if (jumlah <= 0) {
            throw new IllegalArgumentException("Jumlah tarik harus lebih dari 0.");
        }
        if (jumlah > saldo) {
            throw new SaldoTidakCukupException("Saldo tidak cukup.");
        }
        saldo -= jumlah;
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Rekening rek = new Rekening("Budi", 100000);
        int pilihan = -1;

        do {
            System.out.println("\n1. Setor");
            System.out.println("2. Tarik");
            System.out.println("3. Cek Saldo");
            System.out.println("0. Keluar");
            System.out.print("Masukkan pilihan: ");

            try {
                pilihan = input.nextInt();

                switch (pilihan) {
                    case 1:
                        System.out.print("Jumlah setor: ");
                        rek.setor(input.nextDouble());
                        System.out.println("Setor berhasil.");
                        break;
                    case 2:
                        System.out.print("Jumlah tarik: ");
                        rek.tarik(input.nextDouble());
                        System.out.println("Tarik berhasil.");
                        break;
                    case 3:
                        System.out.printf("Saldo %s: Rp%.0f%n", rek.getNama(), rek.getSaldo());
                        break;
                    case 0:
                        System.out.println("Terima kasih.");
                        break;
                    default:
                        System.out.println("Pilihan tidak tersedia.");
                }

            } catch (InputMismatchException e) {
                System.out.println("Terjadi kesalahan!");
                System.out.println("Input harus berupa angka.");
                input.next(); // buang input yang salah agar tidak infinite loop
            } catch (SaldoTidakCukupException e) {
                System.out.println("Gagal: " + e.getMessage());
            } catch (IllegalArgumentException e) {
                System.out.println("Gagal: " + e.getMessage());
            } finally {
                System.out.println("Transaksi selesai.");
            }

        } while (pilihan != 0);
    }
}