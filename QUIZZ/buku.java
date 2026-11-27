package QUIZZ;

public class buku {
    String judul;
    String penulis;
    String tahunterbit;

        public buku (){
            judul = " ";
            penulis = " ";
            tahunterbit = " ";
        }

        public static void tampilkaninfo() {
            System.out.println("=====DATA BUKU=====");
            System.out.println("Judul   : Pemrograman  Java");
            System.out.println("Penulis : Andi");
            System.out.println("Tahun Terbit : 2024");

            System.out.println("=====DATA BUKU=====");
            System.out.println("Judul   : Dasar Pemrograman");
            System.out.println("Penulis : Budi");
            System.out.println("Tahun Terbit : 2023");
        }
        public static void main(String[] args) {
        tampilkaninfo();
        }

}
