package pertemuan2;

import java.util.Scanner;

public class Balok_Tugas1 {
    public static void main(String[] args) {  
        Scanner input = new Scanner(System.in);
        double panjang, lebar, tinggi, luasPermukaan, volume;

        System.out.print("Masukkan panjang balok: ");
        panjang = input.nextDouble();
        System.out.print("Masukkan lebar balok: ");
        lebar = input.nextDouble();
        System.out.print("Masukkan tinggi balok: ");
        tinggi = input.nextDouble();

        luasPermukaan = 2 * ((panjang * lebar) + (panjang * tinggi) + (lebar * tinggi));
        volume = panjang * lebar * tinggi;

        System.out.println("Luas permukaan balok adalah: " + luasPermukaan);
        System.out.println("Volume balok adalah: " + volume);
    }
    
}
