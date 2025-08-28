package Pertemuan4;
public class Dosen {
    
    private int KodeDosen;
    private String Nama;
    private String Email;

    public void info(){
        System.out.println("Saya Dosen ");
    }
    
    public void setKodeDosen(int KodeDosen){
        this.KodeDosen = KodeDosen;
    }
    
    public void setNama(String Nama){
        this.Nama = Nama;
    }
    
    public void setEmail(String Email){
        this.Email = Email;
    }
    
    public int getKodeDosen(){
        return KodeDosen;
    }
    
    public String getNama(){
        return Nama;
    }
    
    public String getEmail(){
        return Email;
    }
}
