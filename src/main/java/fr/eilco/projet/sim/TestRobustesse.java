package fr.eilco.projet.sim;

import fr.eilco.projet.model.*;

import java.util.List;

public class TestRobustesse {
    public static void main(String[] args){
        Gare a = new Gare("A", "Gare A", 0, 0);
        Gare b = new Gare("B", "Gare B", 100, 0);
        Gare c = new Gare("C", "Gare C", 100, 100);
        Segment s1 = new Segment("S1", a, b, 100);
        Segment s2 = new Segment("S2", b, c, 100);

        Itineraire itineraire = new Itineraire(List.of(s1, s2));
        Train train = new Train("t1", 100, itineraire);
        System.out.println(train);
        //train.avancer(1.5);
        train.avancer(10.0);
        train.avancer(10.0);
        train.avancer(10.0);
        System.out.println(train);
    }
}
