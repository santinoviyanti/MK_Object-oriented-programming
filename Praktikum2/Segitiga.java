package Praktikum2;
public class Segitiga extends Bentuk{
    double alas,tinggi;
    
    public Segitiga(double a, double t){
        this.alas = a;
        this.tinggi = t;
    }
    
    @Override
    public double luas(){
        return (alas*tinggi/2);
    }
}