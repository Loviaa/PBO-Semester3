package Pertemuan08;
import java.util.Scanner;

// CLASS INDUK
class Person {
    String nama;
    int umur;

    void tampilkanData() {
        System.out.println("Nama: " + nama);
        System.out.println("Umur: " + umur);
    }
}

// CLASS TURUNAN 1
class Student extends Person {
    String jurusan;

    void tampilkanJurusan() {
        System.out.println("Jurusan: " + jurusan);
    }
}

// CLASS TURUNAN 2
class CollegeStudent extends Student {
    int semester;

    void tampilkanSemester() {
        System.out.println("Semester: " + semester);
    }
}

// CLASS UTAMA
public class MainPerson {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        CollegeStudent s = new CollegeStudent();

        System.out.println("=== DATA MAHASISWA ===");

        System.out.print("Masukkan nama: ");
        s.nama = input.nextLine();

        System.out.print("Masukkan umur: ");
        s.umur = input.nextInt();
        input.nextLine();

        System.out.print("Masukkan jurusan: ");
        s.jurusan = input.nextLine();

        System.out.print("Masukkan semester: ");
        s.semester = input.nextInt();

        System.out.println("\n=== HASIL DATA ===");

        s.tampilkanData();
        s.tampilkanJurusan();
        s.tampilkanSemester();

    }
}