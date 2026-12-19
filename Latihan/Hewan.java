package Latihan;

public class Hewan {
    public void suara(){
        System.out.println("hewan mengeluarkan suara");
    }
}

class kucing extends Hewan {
    @Override
    public void suara(){
        System.out.println("meow meow");
    }
}

class Anjing extends Hewan {
    @Override
    public void suara(){
        System.out.println("Haik haik");
    }
}