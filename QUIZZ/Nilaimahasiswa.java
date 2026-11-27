package QUIZZ;
import java.util.Scanner;

public class Nilaimahasiswa {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        Mahasiswa nilai = new Mahasiswa();

        String nim, nama, status;
        double tugas, uts, uas, nilaiakhir;

        System.out.println("==============================");
        System.out.println("     INPUT NILAI MAHASISWA");
        System.out.println("==============================");

        System.out.print("NIM : ");
        nim = input.nextLine();
        nilai.setNim(nim);

        System.out.print("Nama : ");
        nama = input.nextLine();
        nilai.setNama(nama);

        System.out.print("Nilai Tugas : ");
        tugas = input.nextDouble();
        nilai.setNilaitugas(tugas);

        System.out.print("Nilai UTS : ");
        uts = input.nextDouble();
        nilai.setNilaiuts(uts);

        System.out.print("Nilai UAS : ");
        uas = input.nextDouble();
        nilai.setNilaiuas(uas);

        nilaiakhir = nilai.hitungnilaiakhir();
        status = nilai.cekkelulusan();

        System.out.println("\n==============================");
        System.out.println("        HASIL PENILAIAN");
        System.out.println("==============================");

        System.out.println("NIM          : " + nilai.getNim());
        System.out.println("Nama         : " + nilai.getNama());
        System.out.println("Nilai Tugas  : " + tugas);
        System.out.println("Nilai UTS    : " + uts);
        System.out.println("Nilai UAS    : " + uas);
        System.out.println("Nilai Akhir  : " + nilaiakhir);
        System.out.println("Status       : " + status);

        System.out.println("==============================");

    }
}
