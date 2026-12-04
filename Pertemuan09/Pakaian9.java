package Pertemuan09;
//Hierarchi - banyak anak mewarisi 1 induk

// CLASS INDUK (PARENT / SUPERCLASS)
public class Pakaian9 {

    // Atribut private (Encapsulation)
    private String jenis;
    private String warna;

    // Constructor class induk
    public Pakaian9(String jenis, String warna) {
        this.jenis = jenis;
        this.warna = warna;
    }

    // Getter jenis pakaian
    public String getJenis() {
        return jenis;
    }

    // Getter warna pakaian
    public String getWarna() {
        return warna;
    }
    public String getCatatan() {

        if (warna.trim().equalsIgnoreCase("Putih")) {
            return "Dicuci terpisah dari pakaian berwarna";
        }

        return "";
    }
}

// CLASS ANAK (SUBCLASS)
class Kaos extends Pakaian9 {

    public Kaos(String warna) {
        super("Kaos", warna);
    }
}

// CLASS ANAK (SUBCLASS)
class Kemeja extends Pakaian9 {

    public Kemeja(String warna) {
        super("Kemeja", warna);
    } //manggil constructor dari class induk

}

// CLASS ANAK (SUBCLASS)
class Celana extends Pakaian9 {

    public Celana(String warna) {
        super("Celana", warna);
    } //manggil constructor dari class induk

}

// CLASS ANAK (SUBCLASS)
class Jeans extends Pakaian9 {

    public Jeans() {
        super("Jeans", "Tidak ditentukan");
    } //manggil constructor dari class induk

    @Override
    public String getCatatan() {
        return "Dicuci dalam keadaan terbalik";
    }
}

// CLASS ANAK (SUBCLASS)
class Jaket extends Pakaian9 {

    public Jaket(String warna) {
        super("Jaket", warna);
    }
}

// CLASS ANAK (SUBCLASS)
class Selimut extends Pakaian9 {

    public Selimut(String warna) {
        super("Selimut", warna);
    } //manggil constructor dari class induk

}