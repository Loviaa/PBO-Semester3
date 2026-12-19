package Latihan;

public class Main1 {
    public static void main(String[] args) {
        Buku b = new Buku ("Disney", 50000);

        System.out.println(b.getJudul() + " " + b.getHarga());

        b.setHarga(-1000);
        b.setJudul("Manhwa");
        System.out.println(b.getJudul() + " " + b.getHarga());
    }
}
