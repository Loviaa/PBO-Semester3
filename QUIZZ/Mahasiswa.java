package QUIZZ;
public class Mahasiswa {
    private String nim;
    private String nama;
    private double nilaiTugas;
    private double nilaiUts;
    private double nilaiUas;

    public Mahasiswa (){
        nim = " ";
        nama = " ";
        nilaiTugas = 0;
        nilaiUts = 0;
        nilaiUas = 0;
    }
    public void setNim(String nim) {
        this.nim = nim;
    }
    public String getNim() {
        return nim;
    }

    public void setNama(String nama) {
        this.nama = nama;
    }
    public String getNama() {
        return nama;
    }


    public void setNilaitugas(double nilai) {
        if (nilai >= 0 && nilai <= 100) {
            this.nilaiTugas = nilai;
        } else {
            this.nilaiTugas = 0;
        }
    }

    public double getNilaiTugas() {
        return nilaiTugas;
    }

    public void setNilaiuts(double nilai) {
        if (nilai >= 0 && nilai <= 100) {
            this.nilaiUts = nilai;
        } else {
            this.nilaiUts = 0;
        }
    }

    public double getNilaiuts() {
        return nilaiUts;
    }

    public void setNilaiuas(double nilai) {
        if (nilai >= 0 && nilai <= 100) {
            this.nilaiUas = nilai;
        } else {
            this.nilaiUas = 0;
        }
    }

    public double getNilaiuas() {
        return nilaiUas;
    }

    public double hitungnilaiakhir() {
        return (nilaiTugas * 0.30)
             + (nilaiUts * 0.30)
             + (nilaiUas * 0.40);
    }

    public String cekkelulusan() {
        if (hitungnilaiakhir() >= 60) {
            return "Lulus";
        } else {
            return "Tidak Lulus";
        }
    }
}