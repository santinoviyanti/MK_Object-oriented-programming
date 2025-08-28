package Pertemuan4;
public class DemoSiswa {
    public static void main(String[] args) {
       Siswa s1 = new Siswa();
       Siswa s2 = new Siswa();
      // s1.nrp = 123455;
       //s1.nama="asep";
        //System.out.print(s1.nama +" " + s1.nrp);
      
        s2.setNrp(1234455);
        s2.setNama("Jamilah");
        
        System.out.println("NRP :" + s2.getNrp());
        System.out.println("Nama : " + s2.getNama());
        s1.Info();
    }
    
    
}
