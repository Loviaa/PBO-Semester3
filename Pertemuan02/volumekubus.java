package Pertemuan02;
import java.util.Scanner;

public class volumekubus {
    
    public static void main(String[] args) {
        Scanner input = new Scanner (System.in);

        double sisi, volume;

        System.out.println("==============");
        System.out.println("  LUAS KUBUS  ");
        System.out.println("==============");
        
        System.out.println("masukkan sisi :");
        sisi = input.nextDouble();

        volume = sisi*sisi*sisi;
        System.out.println("volume kubus : "+ volume);
    }
}
