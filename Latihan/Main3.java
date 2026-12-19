package Latihan;
import java.util.Scanner;

public class Main3 {
    public static void main(String[] args) {
        Scanner input = new Scanner (System.in);
        Mahasiswa m = new Mahasiswa ();

        String nama,   nim;
        int umur;
        double ipk;

        System.out.print("Nama : " );
        nama = input.nextLine();
        m.SetNama(nama);

        System.out.print("Nim : " );
        nim = input.nextLine();
        m.SetNim(nim);

        System.out.print("umur : " );
        umur = input.nextInt();
        m.SetUmur(umur);

        System.out.print("Ipk : " );
        ipk = input.nextDouble();
        m.setIpk(ipk);

        System.out.print ("Tampilkan data mahasiswa");
        m.tampilkandata();
    }
}
