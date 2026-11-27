package PT9;
import java.util.Scanner;
//Hybrid - Gabungan dari multilevel dan hierarchical. 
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

// CLASS ANAK
class Reguler extends Layanan {
    public Reguler() {
        super("Reguler", 7000);
    }

    @Override
    public String getEstimasi() {
        return "2-3 hari";
    }
}

// CLASS ANAK
class Express extends Layanan {
    public Express() {
        super("Express", 10000);
    }

    protected Express(String nama, double harga) {
        super(nama, harga);
    }

    @Override
    public String getEstimasi() {
        return "1 hari";
    }
}

// CLASS CUCU
class Sameday extends Express {
    public Sameday() {
        super("Sameday", 15000);
    }

    @Override
    public String getEstimasi() {
        return "3-6 jam";
    }
}

// CLASS UTAMA
public class Hybrid {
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

        Layanan l;

        switch (pilih) {
            case "1":
                l = new Reguler();
                break;
            case "2":
                l = new Express();
                break;
            case "3":
                l = new Sameday();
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
            double diskon = 0;

            if (total >= 100000) {
                diskon = total * 0.10;
                System.out.println("Selamat! Anda mendapat diskon 10%.");
            }

            double bayar = total - diskon;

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