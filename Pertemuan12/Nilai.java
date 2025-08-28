package Pertemuan12;

import java.util.Scanner;

public class Nilai {
    public static void main(String[] args) {
        double absen, tugas, uts, uas, nilaiTotal;
        String grade;
        
        Scanner input = new Scanner(System.in);
        System.out.println("silakan lengkapi");
        System.out.println("masukan nilai absen: ");
        absen = input.nextDouble();
            System.out.println("masukan nila tugas: ");
                tugas = input.nextDouble();
               System.out.println("masukan nilai uts: ");
                    uts = input.nextDouble();
                   System.out.print("masukan nilai uas : ");
            uas = input.nextDouble();
        
            nilaiTotal = (absen * 0.1)+(tugas * 0.2)+ (uts * 0.3)+(uas * 0.4);
            System.out.println("total nilai : " + nilaiTotal);
            
            if (nilaiTotal >=80){
                grade = "A";
            }
            else if (nilaiTotal >=70){
                grade = "B";
            }
            else if (nilaiTotal >=60){
                grade = "C";
            }
            else if (nilaiTotal >=50){
                grade = "D";
            }
            else{
                grade = "E";
            }
           System.out.println("index : " + grade);
               
}
}
