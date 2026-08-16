package fr.eilco.projet.model;

import java.util.List;

public class Itineraire {
    private List<Segment> segmentList;

    public Itineraire(List<Segment> segmentList) {
        this.segmentList = segmentList;
    }

    public List<Segment> getSegments() {
        return segmentList;
    }

    public boolean estVide() {
        return this.segmentList.isEmpty();
    }

    public Segment getNext(Segment current) {
        return segmentList.get(segmentList.lastIndexOf(current) + 1);
    }
}
