package Pertemuan3;
public class Balok {
    public double panjang, lebar, tinggi;
    
    public double Volume(){
    return (panjang * lebar * tinggi);
     
   //  double hitungVolume = panjang * lebar * tinggi;
     //return hitungVolume;  
    }
    
    public void Cetak1(){
    System.out.print("Jadi Volume Balok adalah ");
    }
    
    public double Keliling(){
    return (4 * (panjang + lebar + tinggi));
    }
    
    public void Cetak2(){
    System.out.print("Jadi Keliling Balok adalah ");
    }
    
    public double Luas(){
    return (2 * ((panjang * lebar)+(panjang * tinggi)+(lebar * tinggi)));
    }
    
    public void Cetak3(){
    System.out.print("Jadi Luas Balok adalah ");
    }
    
    }
