package Latihan;

public class Mahasiswa {
    private String nama;
    private String nim;
    private int umur;
    private double ipk;

    public Mahasiswa (){
        nama = " ";
        nim = " ";
        umur = 0;
        ipk = 0;
    }

    public void tampilkandata(){
        System.out.println("Nama : " + nama);
        System.out.println("Nim : " + nim);
        System.out.println("Umur : " + umur);
        System.out.println("ipk : " + ipk);
    }

public void SetNama (String nama){
    this.nama = nama;
}

public void SetNim (String nim){
    this.nim = nim;
}

public void SetUmur (int umur){
    this.umur = umur;
}

public String getNama (){
    return nama;
}

public String getNim (){
    return nim;
}

public int getUmur (){
    return umur;
}

public void setIpk (double ipk){
    this.ipk = ipk;
}

public double getIpk (){
    return ipk;
}

}



