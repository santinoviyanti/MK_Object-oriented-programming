package Pertemuan6;

public class drivera {
    public static void main(String[] args){
        A orangtua = new A();
        B object = new B();
        
        object.setA(78);
        object.setb(80);
        object.showData();
        
        System.out.println("nilai dari class A : " + object.getA());
        System.out.println("nilai dari class B : " + object.getb());
    }
}
