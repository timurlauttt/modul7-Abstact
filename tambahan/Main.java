package tambahan;

abstract class Animal{
    String jenis;
    String nama;

    public Animal(String jenis, String nama){
        this.nama = nama;
        this.jenis = jenis;
    }

    void cetakNama(){
        System.out.println(this.nama);
    }
}

interface Mammal {
    void move();
    void eat();
}

interface Flyer {
    void fly();
}

class Bat extends Animal implements Mammal, Flyer {

    public Bat(){
        super("Batman","Bruce Wayne");
    }

    @Override
    public void move() {
        System.out.println("Berjalan");
    }
    
    @Override
    public void eat() {
        System.out.println("Makan serangga");
    }
    
    @Override
    public void fly() {
        System.out.println("Terbang");
    }
}

