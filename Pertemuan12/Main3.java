package Pertemuan12;
import java.util.Scanner;
import java.util.InputMismatchException;

public class Main3 {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        Pengiriman[] layanan = {
            new Reguler(),
            new Express(),
            new ExpressPremium()
        };

        int jumlahTransaksi = 0;
        int totalPendapatan = 0;

        boolean keluar = false;

        while (!keluar) {

            boolean berhasil = false;

            try {

                System.out.println("===== MENU PENGIRIMAN =====");
                System.out.println("1. Reguler");
                System.out.println("2. Express");
                System.out.println("3. Express Premium");
                System.out.println("0. Keluar");

                System.out.print("Pilih layanan: ");
                int pilihan = input.nextInt();

                if (pilihan == 0) {
                    keluar = true;
                } else {

                    if (pilihan < 1 || pilihan > 3) {
                        throw new ArrayIndexOutOfBoundsException();
                    }

                    Pengiriman pengiriman = layanan[pilihan - 1];

                    input.nextLine();

                    System.out.print("Nama pelanggan: ");
                    String nama = input.nextLine();

                    System.out.print("Berat barang: ");
                    int berat = input.nextInt();

                    if (berat < 1) {
                        throw new Exception(
                            "Berat barang harus lebih dari 0 kg."
                        );
                    }

                    if (berat > 50) {
                        throw new Exception(
                            "Berat barang tidak boleh lebih dari 50 kg."
                        );
                    }

                    int total = pengiriman.hitungBiaya(berat);

                    System.out.println("\n===== STRUK PENGIRIMAN =====");
                    System.out.println("Nama pelanggan: " + nama);
                    System.out.println("Jenis layanan: " + pengiriman.namaLayanan);
                    System.out.println("Berat barang: " + berat + " kg");
                    System.out.println("Tarif per kg: Rp" + pengiriman.tarifPerKg);
                    System.out.println("Biaya tambahan: Rp" + pengiriman.biayaTambahan);
                    System.out.println("Total biaya: Rp" + total);

                    jumlahTransaksi++;
                    totalPendapatan += total;

                    berhasil = true;

                    System.out.println("\nTransaksi berhasil.");
                }

            } catch (InputMismatchException e) {

                System.out.println("\nInput harus berupa bilangan bulat.");
                input.nextLine();

            } catch (ArrayIndexOutOfBoundsException e) {

                System.out.println("\nPilihan layanan tidak tersedia.");

            } catch (Exception e) {

                System.out.println("\n" + e.getMessage());

            } finally {

                if (!keluar) {

                    if (berhasil) {
                        System.out.println("Proses transaksi selesai.\n");
                    } else {
                        System.out.println("Transaksi gagal.");
                        System.out.println("Proses transaksi selesai.\n");
                    }
                }
            }
        }

        System.out.println("\nJumlah transaksi berhasil: " + jumlahTransaksi);
        System.out.println("Total pendapatan: Rp" + totalPendapatan);

        System.out.println("\nTerima kasih. Program selesai.");

        input.close();
    }
}