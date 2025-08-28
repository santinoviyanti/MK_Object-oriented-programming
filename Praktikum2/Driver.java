package Praktikum2;
public class Driver {
    public static void main(String[] args) {
        PersegiPanjang pp = new PersegiPanjang(10, 5);
        BujurSangkar bs = new BujurSangkar(7);
        Balok b = new Balok(2, 9, 4);
        Segitiga s = new Segitiga(3, 8);
        Lingkaran l = new Lingkaran(3, 3.14);

        System.out.println("Luas persegi panjang: " + pp.luas());
        System.out.println("Luas bujur sangkar: " + bs.luas());
        System.out.println("Luas balok: " + b.luas());
        System.out.println("Luas segitiga: " + s.luas());
        System.out.println("Luas lingkaran; " + l.luas());
    }
}
