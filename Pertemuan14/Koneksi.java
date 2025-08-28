package Pertemuan14;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.*;

public class Koneksi {
    private Connection kon;
   
   public Koneksi(){
       try{
           Class.forName("com.mysql.cj.jdbc.Driver");
           kon = DriverManager.getConnection("jdbc:mysql://localhost:3306/form_inputnilai","root","");
           System.out.println("koneksi sukses"); 
           
       }catch (Exception e){
           System.out.println(e);
       }
   }
   
   public Connection getConection(){
       return kon;
   }
}
