package Projek_Individu;
//Hierarchi - banyak anak mewarisi 1 induk
// CLASS INDUK (PARENT / SUPERCLASS)

public class Pakaian {

    // Atribut private (Encapsulation)
    private String jenis;
    private String warna;

    // Constructor class induk
    public Pakaian(String jenis, String warna) {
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
class Kaos extends Pakaian {

    public Kaos(String warna) {
        super("Kaos", warna);
    }
}

// CLASS ANAK (SUBCLASS)
class Kemeja extends Pakaian {

    public Kemeja(String warna) {
        super("Kemeja", warna);
    } //manggil constructor dari class induk

}

// CLASS ANAK (SUBCLASS)
class Celana extends Pakaian {

    public Celana(String warna) {
        super("Celana", warna);
    } //manggil constructor dari class induk

}

// CLASS ANAK (SUBCLASS)
class Jeans extends Pakaian {

    public Jeans() {
        super("Jeans", "Tidak ditentukan");
    } //manggil constructor dari class induk


    // 
    @Override
    public String getCatatan() {
        return "Dicuci dalam keadaan terbalik";
    }
}

// CLASS ANAK (SUBCLASS)
class Jaket extends Pakaian {

    public Jaket(String warna) {
        super("Jaket", warna);
    }
}

// CLASS ANAK (SUBCLASS)
class Selimut extends Pakaian {

    public Selimut(String warna) {
        super("Selimut", warna);
    } //manggil constructor dari class induk

}