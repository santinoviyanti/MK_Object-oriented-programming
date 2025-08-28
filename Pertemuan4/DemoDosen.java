package Pertemuan4;
public class DemoDosen {
    public static void main(String[] args) {
        Dosen d1 = new Dosen();
        
        d1.setKodeDosen(12345);
        d1.setNama("jamilah");
        d1.setEmail("Jamilah.com");
        
        System.out.println("Kode Dosen " + d1.getKodeDosen());
        System.out.println("Nama " + d1.getNama());
        System.out.println("Email " + d1.getEmail());
        d1.info();
    }
}
