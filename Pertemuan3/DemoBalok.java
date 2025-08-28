package Pertemuan3;
public class DemoBalok {
    public static void main(String[] args) {
        
        Balok bk1 = new Balok();
        Balok bk2 = new Balok();
        Balok bk3 = new Balok();
        
        bk1.panjang = 78.5;
        bk1.lebar = 70.5;
        bk1.tinggi = 77.5;
        
        bk1.Cetak1();
        System.out.println(bk1.Volume());
        
        bk2.panjang = 1;
        bk2.lebar = 2;
        bk2.tinggi = 3;
        
        bk2.Cetak2();
        System.out.println(bk2.Keliling());
        
        bk3.panjang = 1;
        bk3.lebar = 2;
        bk3.tinggi = 3;
        
        bk3.Cetak3();
        System.out.println(bk3.Luas());
    }
    
}
