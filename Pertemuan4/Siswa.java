package Pertemuan4;
public class Siswa {
    private int nrp;
    private String nama;

    public void Info() {
    System.out.println("Saya siswa PENS");	
    }
                
    public void setNrp(int nrp){
    this.nrp = nrp;
    }

    public void setNama(String nama){
    this.nama= nama;
    }  

public int getNrp(){
return nrp;
}
                
public String getNama(){
return nama;
}

}
