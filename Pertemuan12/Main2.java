package Pertemuan12;
import java.util.Scanner;
import java.util.InputMismatchException;

public class Main2 {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        boolean berhasil = false; //nilai awal

        while (!berhasil) {

            try {
                System.out.println("=====  PARKIR =====");
                System.out.println("1. Motor");
                System.out.println("2. Mobil");
                System.out.println("3. Bus");

                System.out.print("Pilih jenis kendaraan: ");
                int pilihan = input.nextInt();

                System.out.print("Lama parkir : ");
                int jam = input.nextInt();

                Kendaraan kendaraan; // 

                if (pilihan == 1) {
                    kendaraan = new Motor();

                } else if (pilihan == 2) {
                    kendaraan = new Mobil();

                } else if (pilihan == 3) {
                    kendaraan = new Bus();

                } else {

                    throw new IllegalArgumentException(
                        "Pilihan kendaraan tidak tersedia."
                    );
                }

                if (jam <= 0) {

                    throw new IllegalArgumentException(
                        "Lama parkir harus lebih dari 0 jam."
                    );

                }

                int total = kendaraan.hitungBiaya(jam);

                System.out.println("\n===== STRUK PARKIR =====");            
                System.out.println("Jenis kendaraan: " + kendaraan.jenisKendaraan);
                System.out.println("Tarif per jam: Rp. " + kendaraan.tarifPerJam);
                System.out.println("Lama parkir: " + jam + " jam");
                System.out.println("Total biaya: Rp" + total);

                berhasil = true;

            } catch (InputMismatchException e) {

                System.out.println("Terjadi kesalahan!");
                System.out.println("Input harus berupa angka.");

                input.nextLine();

            } catch (IllegalArgumentException e) {

                System.out.println("Terjadi kesalahan!");
                System.out.println(e.getMessage());

            } finally {
                if (berhasil) {
                    System.out.println("\nProses pengecekan parkir selesai.");
                } else {
                    System.out.println("\nProses pengecekan parkir selesai.");
                    System.out.println("\nSilakan masukkan kembali data.\n");
                }

            }
        }
        input.close();

    }

}

