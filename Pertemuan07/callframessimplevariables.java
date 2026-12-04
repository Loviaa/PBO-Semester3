package Pertemuan07;

public class callframessimplevariables {

    // Method A memiliki variabel lokal angka = 10
    static void methodA() {
        int angka = 10;
        System.out.println("Method A - angka = " + angka);
        methodB(); // Memanggil Method B
        System.out.println("Kembali ke Method A - angka = " + angka);
    }

    // Method B memiliki variabel lokal angka = 20
    static void methodB() {
        int angka = 20;
        System.out.println("Method B - angka = " + angka);
        methodC(); // Memanggil Method C
    }

    // Method C memiliki variabel lokal angka = 30
    static void methodC() {
        int angka = 30;
        System.out.println("Method C - angka = " + angka);
    }
    
    // Method utama
    public static void main(String[] args) {
        int angka = 5;
        System.out.println("Main - angka = " + angka);
        methodA(); // Memanggil Method A
        System.out.println("Kembali ke Main - angka = " + angka);
    }
}
