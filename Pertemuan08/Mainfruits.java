package Pertemuan08;
import java.util.Scanner;

// class induk
class Fruits {
    String nama, warna, rasa;

    void tampilkanBuah() {
        System.out.println("Nama: " + nama);
        System.out.println("Warna: " + warna);
        System.out.println("Rasa: " + rasa);
    }
}

// class anak
class BuahLokal extends Fruits {
    void asal() {
        System.out.println("Asal: Indonesia");
    }
}

class BuahImpor extends Fruits {
    void asal() {
        System.out.println("Asal: Luar Negeri");
    }
}

public class Mainfruits {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        BuahLokal lokal = new BuahLokal();

        System.out.println("=== BUAH LOKAL ===");

        System.out.print("Nama: ");
        lokal.nama = input.nextLine();

        System.out.print("Warna: ");
        lokal.warna = input.nextLine();

        System.out.print("Rasa: ");
        lokal.rasa = input.nextLine();

        lokal.tampilkanBuah();
        lokal.asal();

        BuahImpor impor = new BuahImpor();

        System.out.println("\n=== BUAH IMPOR ===");

        System.out.print("Nama: ");
        impor.nama = input.nextLine();

        System.out.print("Warna: ");
        impor.warna = input.nextLine();

        System.out.print("Rasa: ");
        impor.rasa = input.nextLine();

        impor.tampilkanBuah();
        impor.asal();

        input.close();
    }
}
