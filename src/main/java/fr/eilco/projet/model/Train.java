package fr.eilco.projet.model;

import java.util.List;

import static java.lang.System.exit;

public class Train {
    private String id;
    private double vitesse;
    private int indexSegment;
    private Itineraire itineraire;
    private Segment segmentCourant;
    private double s;

    public Train(String id, double vitesse, Itineraire itineraire) {
        this.id = id;
        this.vitesse = vitesse;
        this.itineraire = itineraire;
        this.segmentCourant = (Segment) itineraire.getSegments().getFirst();
        this.indexSegment = 0;
        this.s = 0;
    }

    public void avancer(double dt) {
        if(estTermine()) {
            return;
        }
        if(!segmentCourant.reserver(this.id)){
            return;
        }
        this.s = this.s + vitesse * dt;

        while(this.segmentCourant != null && this.s >= this.segmentCourant.longueur()){
            Segment nextStep = segmentSuivant();
            if(nextStep == null){
                this.segmentCourant.liberer(this.id);
                this.segmentCourant = null;
            }else if(!nextStep.reserver(this.id)){
                this.s = this.segmentCourant.longueur();
                return;
            }else{
                Segment ancien = this.segmentCourant;
                ancien.liberer(this.id);
                this.s = this.s - ancien.longueur();
                this.segmentCourant = nextStep;
                List<Segment> segments = this.itineraire.getSegments();
                if(this.indexSegment < segments.size() && ancien == segments.get(this.indexSegment)
                        && this.indexSegment + 1 < segments.size()
                        && segments.get(this.indexSegment + 1) == nextStep){
                    this.indexSegment = this.indexSegment + 1;
                }
            }
        }
    }

    private Segment segmentSuivant() {
        Noeud arrivee = this.segmentCourant.getExtremite2();
        if(arrivee instanceof Aiguillage){
            Segment sortie = ((Aiguillage) arrivee).getSortieActive();
            if(sortie == null || sortie.getExtremite1() == null || sortie.getExtremite2() == null){
                return null;
            }
            return sortie;
        }
        List<Segment> segments = this.itineraire.getSegments();
        int nextIndex = this.indexSegment + 1;
        if(this.indexSegment < segments.size() && this.segmentCourant == segments.get(this.indexSegment)
                && nextIndex < segments.size()){
            return segments.get(nextIndex);
        }
        return null;
    }

    public boolean estTermine() {
        //System.out.println(itineraire.getSegments().get(2));
        return this.segmentCourant == null;
    }

    public Segment getCurrentSegment(){
        return this.segmentCourant;
    }

    public double getCurrentIndex(){
        return this.s;
    }

    public String getId(){
        return this.id;
    }

    @Override
    public String toString() {
        return "Train{" +
                "id='" + id + '\'' +
                ", vitesse=" + vitesse +
                ", indexSegment=" + indexSegment +
                ", segmentCourant=" + (String)(segmentCourant != null ? segmentCourant.getId() : "") +
                ", s=" + s +
                '}';
    }
}
