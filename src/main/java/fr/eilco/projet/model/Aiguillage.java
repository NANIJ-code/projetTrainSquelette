package fr.eilco.projet.model;

public class Aiguillage extends Noeud{

    Segment sortie1;
    Segment sortie2;
    Segment sortieActive;

    public Aiguillage(String id, float x, float y) {
        super(id, x, y);
        this.sortie1 = new Segment();
        this.sortie2 = new Segment();
        this.sortieActive = new Segment();
    }

    public Segment getSortieActive(){
        return this.sortieActive;
    }

    public Segment getSortie1(){
        return this.sortie1;
    }

    public Segment getSortie2(){
        return this.sortie2;
    }

    public void definirSorties(Segment seg1, Segment seg2){
        this.sortie1 = seg1;
        this.sortie2 = seg2;
        this.sortieActive = seg1;
    }


    public void basculer(){
        if(this.sortieActive.equals(sortie1))
            this.sortieActive = sortie2;
        else
            this.sortieActive = sortie1;
    }

}
