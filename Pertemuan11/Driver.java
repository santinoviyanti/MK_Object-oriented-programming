package Pertemuan11;
public class Driver {
    public static void main(String[] args) {
        penyanyi p;
        
        PenyanyiJazz pj = new PenyanyiJazz();
        p = pj;
        p.bernyanyi();
        
        PenyanyiPop pp = new PenyanyiPop();
        p = pp;
        p.bernyanyi();
        
        PenyanyiDangdut pd = new PenyanyiDangdut();
        p = pd;
        p.bernyanyi();
    }  
}