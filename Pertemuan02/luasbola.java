package Pertemuan02;
import java.util.Scanner;

public class luasbola {
    
    public static void main(String[] args) {
        Scanner input =new Scanner (System.in);

        double r, luas;

        System.out.println("==============");
        System.out.println("  LUAS BOLA");
        System.out.println("==============");

        System.out.print("Masukkan jarijari : ");
        r = input.nextDouble();

        luas = 4*Math.PI*r*r;
        System.out.print("luas bola : "+ Math.ceil(luas) );
    }
}

