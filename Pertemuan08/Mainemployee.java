package Pertemuan08;
import java.util.Scanner;

// CLASS induk (SUPERCLASS)
class Employee {
    String nama;
    int umur;
    double gaji;

    // Method untuk menampilkan data karyawan
    void tampilkanData() {
        System.out.println("Nama  : " + nama);
        System.out.println("Umur  : " + umur + " tahun");
        System.out.println("Gaji  : Rp" + gaji);
    }
}

// CLASS ANAK 1 (SUBCLASS)
class Cashier extends Employee {
    void tugas() {
        System.out.println("Tugas: Melayani pembeli");
    }
}

// CLASS ANAK 2 (SUBCLASS)
class Sales extends Employee {
    void tugas() {
        System.out.println("Tugas: Menjual barang");
    }
}

// CLASS ANAK 3 (SUBCLASS)
class WarehouseStaff extends Employee {
    void tugas() {
        System.out.println("Tugas: Mengatur stok");
    }
}

// CLASS UTAMA
public class Mainemployee {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Objek DATA KASIR
        Cashier kasir = new Cashier();
        System.out.println("=== DATA KASIR ===");

        System.out.print("Nama: ");
        kasir.nama = input.nextLine();

        System.out.print("Umur: ");
        kasir.umur = input.nextInt();

        System.out.print("Gaji: ");
        kasir.gaji = input.nextDouble();
        input.nextLine();

        kasir.tampilkanData();
        kasir.tugas();

        // DATA SALES
        Sales sales = new Sales();
        System.out.println("=== DATA SALES ===");

        System.out.print("Nama: ");
        sales.nama = input.nextLine();

        System.out.print("Umur: ");
        sales.umur = input.nextInt();

        System.out.print("Gaji: ");
        sales.gaji = input.nextDouble();
        input.nextLine();

        sales.tampilkanData();
        sales.tugas();

        // DATA GUDANG
        WarehouseStaff gudang = new WarehouseStaff();
        System.out.println("=== DATA GUDANG ===");

        System.out.print("Nama: ");
        gudang.nama = input.nextLine();
        
        System.out.print("Umur: ");
        gudang.umur = input.nextInt();

        System.out.print("Gaji: ");
        gudang.gaji = input.nextDouble();

        gudang.tampilkanData();
        gudang.tugas();

    }
}
