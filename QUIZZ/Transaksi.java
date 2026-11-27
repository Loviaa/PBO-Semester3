package QUIZZ;
import java.util.Scanner;

public class Transaksi {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        String kodeBarang, namaBarang;
        double harga;
        int stok, pilihan, jumlah;

        System.out.println("==============================");
        System.out.println("     SISTEM TOKO BARANG");
        System.out.println("==============================");

        System.out.print("Kode Barang : ");
        kodeBarang = input.nextLine();

        System.out.print("Nama Barang : ");
        namaBarang = input.nextLine();

        System.out.print("Harga Barang : ");
        harga = input.nextDouble();

        System.out.print("Stok Awal : ");
        stok = input.nextInt();

        if (harga <= 0 || stok < 0) {
            System.out.println("Harga atau stok tidak valid!");
            input.close();
            return;
        }

        Barang barang = new Barang(kodeBarang, namaBarang, harga, stok);

        do {
            System.out.println("\n==============================");
            System.out.println("        MENU TRANSAKSI");
            System.out.println("==============================");
            System.out.println("1. Tampilkan Barang");
            System.out.println("2. Tambah Stok");
            System.out.println("3. Beli Barang");
            System.out.println("4. Keluar");
            System.out.print("Pilih Menu : ");

            pilihan = input.nextInt();

            switch (pilihan) {

                case 1:
                    System.out.println("\n====== DATA BARANG ======");
                    System.out.println("Kode Barang : " + barang.getKodeBarang());
                    System.out.println("Nama Barang : " + barang.getNamaBarang());
                    System.out.println("Harga       : Rp" + barang.getHarga());
                    System.out.println("Stok        : " + barang.getStok());
                    break;

                case 2:
                    System.out.print("Jumlah stok tambahan : ");
                    jumlah = input.nextInt();

                    barang.tambahStok(jumlah);
                    break;

                case 3:
                    System.out.print("Jumlah pembelian : ");
                    jumlah = input.nextInt();

                    if (jumlah > 0 && jumlah <= barang.getStok()) {

                        double total = barang.hitungTotal(jumlah);
                        boolean berhasil = barang.jualBarang(jumlah);

                        if (berhasil) {
                            System.out.println("\n====== DETAIL PEMBELIAN ======");
                            System.out.println("Nama Barang : " + barang.getNamaBarang());
                            System.out.println("Harga       : Rp" + barang.getHarga());
                            System.out.println("Jumlah      : " + jumlah);
                            System.out.println("Subtotal    : Rp" + (barang.getHarga() * jumlah));

                            if (barang.getHarga() * jumlah >= 500000) {
                                System.out.println("Diskon 10%  : Rp" + (barang.getHarga() * jumlah * 0.10));
                            } else {
                                System.out.println("Diskon      : Rp0");
                            }

                            System.out.println("Total Bayar : Rp" + total);
                            System.out.println("Sisa Stok   : " + barang.getStok());
                            System.out.println("Pembelian berhasil!");
                        }

                    } else {
                        barang.jualBarang(jumlah);
                    }
                    break;

                case 4:
                    System.out.println("Terima kasih sudah bertransaksi!");
                    break;

                default:
                    System.out.println("Pilihan tidak tersedia!");
            }

        } while (pilihan != 4);
    }
}
