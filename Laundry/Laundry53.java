import java.util.Scanner;

public class Laundry53 {

    private String namapelanggan;
    private String nohp;
    private String namalayanan;
    private double hargaperkg;
    private double beratpakaian;

    public void setnamapelanggan (String nama){
        this.namapelanggan = nama;
    }

    public String getnamapelanggan (){
        return namapelanggan;
    }

    public void setnohp (String hp){
        this.nohp = hp;
    }

    public String getnohp (){
        return nohp;
    }

    public void setnamalayanan(String layanan){
        this.namalayanan = layanan;
    }

    public String getnamalayanan(){
        return namalayanan;
    }

    public void sethargaperkg (double harga){
        if (harga > 0){
            this.hargaperkg = harga;
        } else{
            this.hargaperkg = 0;
        }
    }

    public double gethargaperkg(){
        return hargaperkg;
    }

    public void setberatpakaian(double berat){
        if (berat > 0 ){
            this.beratpakaian = berat;
        }
        else{
            this.beratpakaian = 0;
        }
    }

    public double getberatpakaian (){
        return beratpakaian;
    }

    //Hitung total biaya
    public double hitungtotal (){
        return beratpakaian * hargaperkg;
    }

    //Hitung Diskon
    public double hitungdiskon (double totalbiaya){
        return totalbiaya  * 0.10;
    }










}

    