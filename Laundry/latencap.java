public class latencap {
    //Atribut
    private String namapelanggan;
    private String nohp;
    private String jenislayanan;
    private double beratpakaian;
    private double hargaperkg;

    //Constructor
    public latencap (){
        namapelanggan = "";
        nohp = "";
        jenislayanan = "";
        beratpakaian = 0;
        hargaperkg = 0;
    }
    
    //setter
    public void setnamapelanggan (String nama){
        this.namapelanggan = nama;
    }
    //Getter
    public String getnamapelanggan (){
        return namapelanggan;
    }

    public void setnohp (String no){
        this.nohp = no;
    }
    public String getnohp (String no){
        return nohp;
    }

    public void setjenislayanan (String layanan){
        this.jenislayanan = layanan;
    }
    public String getjenislayanan (){
        return jenislayanan;
    }

    public void setberatpakaian (double berat){
        if (berat > 0) { 
            this.beratpakaian = berat;
        }else {
            this.beratpakaian = 0;
        }
        
    }
    public double getberatpakaian (){
        return beratpakaian;
    }

    public void sethargaperkg (double harga){
        if (harga > 0 ){
            this.hargaperkg = harga;
        }else{
            this.hargaperkg = 0;
        }
    }
    public double gethargaperkg (){
        return hargaperkg;
    }

    //Method hitung biaya total
    public double hitungtotal(){
        return hargaperkg * beratpakaian;
    }

    //diskon
    public double hitungdiskon (double totalbiaya){
        return totalbiaya * 0.10;
    }
}
