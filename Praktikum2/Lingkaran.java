package Praktikum2;
public class Lingkaran extends Bentuk{
    double phi;
    double jari;
    
    public Lingkaran (double r, double phi){
        this.jari = r;
        this.phi = phi;
    }
    
    @Override
    public double luas(){
        return (phi * jari * jari);
    }
}