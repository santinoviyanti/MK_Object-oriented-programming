package Praktikum2;
public class Balok extends Bentuk{
    double panjang,lebar,tinggi;
    
    public Balok(double p, double l, double t){
        this.panjang = p;
        this.lebar = l;
        this.tinggi = t;
    }
    
    @Override
    public double luas(){
        return (panjang*lebar*tinggi);
    }
    
}