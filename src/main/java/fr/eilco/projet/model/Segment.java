package fr.eilco.projet.model;

import java.util.Objects;

public class Segment implements Reservable{
    private String id;
    private double vitesseMax;
    private Noeud extremite1;
    private Noeud extremite2;
    private String reservePar;

    public Segment(String id, Noeud extremite1, Noeud extremite2, double vitesseMax) {
        this.id = id;
        this.vitesseMax = vitesseMax;
        this.extremite1 = extremite1;
        this.extremite2 = extremite2;
        this.reservePar = new String();
    }

    public Segment() {
        this.id = "0";
        this.vitesseMax = 0.0;
        this.extremite1 = null;
        this.extremite2 = null;
        this.reservePar = "";
    }

    public double longueur(){
        return Math.sqrt(Math.pow(extremite2.getX()- extremite1.getX(), 2) + Math.pow(extremite2.getY()- extremite1.getY(), 2));
    }

    public Noeud autreExtremite (Noeud extremite){
        return extremite1.equals(extremite)? extremite2 : extremite1;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public double getVitesseMax() {
        return vitesseMax;
    }

    public void setVitesseMax(double vitesseMax) {
        this.vitesseMax = vitesseMax;
    }

    public Noeud getExtremite1() {
        return extremite1;
    }

    public void setExtremite1(Noeud extremite1) {
        this.extremite1 = extremite1;
    }

    public Noeud getExtremite2() {
        return extremite2;
    }

    public void setExtremite2(Noeud extremite2) {
        this.extremite2 = extremite2;
    }

    public boolean reserver(String trainId){
        if(this.reservePar.equals(trainId) || this.estLibre()){
            this.reservePar = trainId;
            return true;
        }else{
            return false;
        }
    }
    public void liberer (String trainId){
        if(this.reservePar.equals(trainId))
            this.reservePar = "";
    }
    public boolean estLibre(){
        return this.reservePar.isEmpty();
    }
    public String reservePar(){
        return this.reservePar;
    }

    @Override
    public String toString() {
        return "Segment{" +
                "id='" + id + '\'' +
                '}';
    }
}
