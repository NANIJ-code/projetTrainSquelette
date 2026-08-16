package fr.eilco.projet.model;

import java.util.ArrayList;
import java.util.List;

public class Reseau {
    private ArrayList<Noeud> noeudList;
    private ArrayList<Segment> segmentList;
    private ArrayList<Train> trainList;

    public Reseau() {
        this.noeudList = new ArrayList<Noeud>();
        this.segmentList = new ArrayList<Segment>();
        this.trainList = new ArrayList<Train>();
    }

    public void ajouterNoeud (Noeud nouveauNoeud) {
        if(!this.noeudList.contains(nouveauNoeud))
            this.noeudList.add(nouveauNoeud);
        else
            System.out.println("Noeud déjà existant");
    }

    public void ajouterSegment (Segment nouveauSegment) {
        if(!segmentList.contains(nouveauSegment))
            this.segmentList.add(nouveauSegment);
        else
            System.out.println("Noeud déjà existant");
    }

    @Override
    public String toString() {
        return "Votre reseau contient :\n" + this.segmentList.size()
                + (segmentList.size() > 1 ? " segments" : " segment") +
                " " + noeudList.size() + (noeudList.size() > 1 ? " noeuds " : " noeud " ) + "et " + + this.trainList.size() + (trainList.size() > 1 ? " trains " : " train " );
    }

    public List<Train> getTrains(){
        return this.trainList;
    }

    public List<Segment> getSegments(){
        return this.segmentList;
    }

    public List<Noeud> getNoeuds(){
        return this.noeudList;
    }

    public void ajouterTrain(Train newTrain){
        this.trainList.add(newTrain);
    }
}
