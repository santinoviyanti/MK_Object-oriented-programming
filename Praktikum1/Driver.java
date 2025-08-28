package Praktikum1;
public class Driver {
    public static void main(String[] args) {
        AlatMusikPetik gitar;
        gitar = new Gitar ("gitar");
        gitar.mainkan();
        gitar.setelNada();
        
        AlatMusikGesek biola;
        biola = new Biola("biola");
        biola.mainkan();
        biola.setelNada();
        
        AlatMusikPukul drum;
        drum = new Drum("drum");
        drum.mainkan();
        drum.setelNada();
        
        AlatMusikTiup suling;
        suling = new Suling("suling");
        suling.mainkan();
        suling.setelNada();

    }
}