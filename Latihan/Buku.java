package Latihan;

public class Buku {
    private String judul;
    private double harga;

    public Buku (String judul, double harga){
        this.judul = judul;
        setHarga(harga); //supaya aturan minus jadi 0
    }

    public void setJudul (String judul){
        this.judul = judul;
    }

    public String getJudul (){
        return judul;
    }

    public void setHarga (double harga){
        if (harga < 0 ){
            this.harga = 0;
        }else {
            this.harga = harga;
        }
    }

    public double getHarga (){
        return harga;
    }


}