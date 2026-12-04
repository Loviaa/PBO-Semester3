package Pertemuan07;

public class typicalcallingsequence {

    // Method A memanggil Method B
    static void methodA() {
        System.out.println("Masuk Method A");
        methodB();
        System.out.println("Kembali ke Method A");
    }

    // Method B memanggil Method C
    static void methodB() {
        System.out.println("Masuk Method B");
        methodC();
        System.out.println("Kembali ke Method B");
    }

    // Method C adalah method terakhir yang dipanggil
    static void methodC() {
        System.out.println("Masuk Method C");
        System.out.println("Selesai Method C");
    }
    
    // Method utama, tempat program dimulai
    public static void main(String[] args) {

        System.out.println("Program dimulai");
        methodA(); // Memanggil Method A
        System.out.println("Program selesai");
    }
}
