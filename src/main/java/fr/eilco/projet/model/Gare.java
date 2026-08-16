package fr.eilco.projet.model;

public class Gare extends Noeud{
    private String nom;

    public Gare(String id, String nom, float x, float y) {
        super(id, x, y);
        this.nom = nom;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }
}
