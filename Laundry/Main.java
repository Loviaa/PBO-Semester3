import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner (System.in);
        latencap pp = new latencap ();

        double p, l, luas;

        System.out.println("Masukkan Panjang : ");
        p = input.nextDouble();
        pp.setpanjang(p);

        System.out.println("Masukkan Lebar : ");
        l = input.nextDouble();
        pp.setlebar(l);

        if(pp.setpanjang() > 0 && pp.setlebar()){
            luas = pp.hitungluas();
        }

        



    }
}
