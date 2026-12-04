package Pertemuan01;
import java.util.Scanner;      //agar program bisa nerima input 
public class Luassegitiga {   //Class - wadah untuk menyimpan program yang kita buat 
    public static void main(String[] args) {      //method utama - tempat awal program dijalankan
        Scanner input = new Scanner(System.in);   //untuk program bisa baca input 

        double alas, tinggi,luas;    //deklarasi variabel
                        
        System.out.println("==============");
        System.out.println("LUAS SEGITIGA");
        System.out.println("==============");

        System.out.print("Masukkan alas: ");     //menampilkan tulisan ke layar
        alas = input.nextDouble();                 ////menerima input alas dari pengguna
            
        System.out.print("Masukkan tinggi: ");
        tinggi = input.nextDouble();

        luas = 0.5 * alas * tinggi;
        System.out.println("Luas Segitiga = " + luas);
        
    }
}
