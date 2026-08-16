package fr.eilco.projet.sim;

import fr.eilco.projet.model.*;

import java.util.ArrayList;
import java.util.List;

public class Test1 {
    public static void main(String[] args){
        Gare a = new Gare("A", "Gare A", 0, 0);
        Gare b = new Gare("B", "Gare B", 100, 0);
        Gare c = new Gare("C", "Gare B", 200, 0);
        Segment s = new Segment("S1", a, b, 100);
        Segment s2 = new Segment("S2", a, b, 100);
        Segment s3 = new Segment("S2", a, c, 100);

        Itineraire itineraire = new Itineraire(List.of(s, s2));

        Itineraire itineraire2 = new Itineraire(List.of(s3));

        Train train1 = new Train("t1", 50, itineraire);
        Train train2 = new Train("t2", 100, itineraire);
        Train train3 = new Train("t3", 100, itineraire2);

        System.out.println(train3);

        train3.avancer(10);
        train3.avancer(10);
        train3.avancer(10);

        System.out.println(train3);

    }
}
