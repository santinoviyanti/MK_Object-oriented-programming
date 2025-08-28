package Praktikum1;
public class AlatMusikTiup implements AlatMusik {
    protected String nama;
    
    public void mainkan() {
        System.out.println (ambilNama() + "dimainkan dengan cara ditiup" );
    }

    public void setelNada() {
        System.out.println("setel nada pada " + ambilNama());
    }

    public String ambilNama() {
        return nama;
    }  
}