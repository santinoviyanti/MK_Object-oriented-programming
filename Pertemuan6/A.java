package Pertemuan6;

public class A {
    private int a;
    
    public void setA(int nilai){
        this.a=nilai;
    }
    
    public int getA(){
        return a;
    }
    
    public void showData(){
        System.out.println("Nilai : " + getA());
    }
}
    
class B extends A{
    private int b;
    public void setb(int nilai){
        this.b=nilai;
    }
    
    public int getb(){
        return b;
    }
    public void showData(){
        System.out.println("Nilai A: " + getb());
    }
}
