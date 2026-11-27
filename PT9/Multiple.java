package PT9;
import java.util.Scanner;
//Multiple - Satu anak, banyak induk
// INTERFACE
interface Diskon {
    double hitungDiskon(double total);
}

// CLASS INDUK
class Layanan {
    private String nama;
    private double harga;

    public Layanan(String nama, double harga) {
        this.nama = nama;
        this.harga = harga;
    }

    public String getNama() {
        return nama;
    }

    public double getHarga() {
        return harga;
    }

    public String getEstimasi() {
        return "Sesuai antrian";
    }
}

// CLASS ANAK + INTERFACE
class LayananLaundry extends Layanan implements Diskon {

    private String estimasi;

    public LayananLaundry(String nama, double harga,
                        String estimasi) {
        super(nama, harga);
        this.estimasi = estimasi;
    }

    @Override
    public String getEstimasi() {
        return estimasi;
    }

    @Override
    public double hitungDiskon(double total) {
        if (total >= 100000) {
            return total * 0.10;
        }
        return 0;
    }
}

// CLASS UTAMA
public class Multiple {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.println("===== LAUNDRY SERVICE =====");

        System.out.print("Nama pelanggan: ");
        String nama = input.nextLine();

        System.out.println("\n===== PILIH LAYANAN =====");
        System.out.println("1. Reguler - Rp7.000/kg");
        System.out.println("2. Express - Rp10.000/kg");
        System.out.println("3. Sameday - Rp15.000/kg");

        System.out.print("Pilih layanan (1-3): ");
        String pilih = input.nextLine().toUpperCase();

        LayananLaundry l;

        switch (pilih) {
            case "1":
                l = new LayananLaundry(
                    "Reguler", 7000, "2-3 hari");
                break;
            case "2":
                l = new LayananLaundry(
                    "Express", 10000, "1 hari");
                break;
            case "3":
                l = new LayananLaundry(
                    "Sameday", 15000, "3-6 jam");
                break;
            default:
                System.out.println("Pilihan tidak tersedia!");
                input.close();
                return;
        }

        System.out.print("Berat pakaian (kg): ");
        double berat = input.nextDouble();

        if (berat <= 0) {
            System.out.println("Berat harus lebih dari 0 kg!");
        } else {

            double total = berat * l.getHarga();
            double diskon = l.hitungDiskon(total);
            double bayar = total - diskon;

            if (diskon > 0) {
                System.out.println("Selamat! Anda mendapat diskon 10%.");
            }

            System.out.println("\n===== STRUK LAUNDRY =====");
            System.out.println("Nama pelanggan : " + nama);
            System.out.println("Jenis layanan  : " + l.getNama());
            System.out.println("Harga per kg   : Rp" + l.getHarga());
            System.out.println("Berat          : " + berat + " kg");
            System.out.println("Estimasi       : " + l.getEstimasi());
            System.out.println("Total awal     : Rp" + total);
            System.out.println("Diskon         : Rp" + diskon);
            System.out.println("Total bayar    : Rp" + bayar);
        }

        input.close();
    }
}