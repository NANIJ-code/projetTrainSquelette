package fr.eilco.projet.model;

import java.util.List;

public class TestSignal {
    public static void main(String[] args) {
        Gare a = new Gare("A", "Gare A", 20, 50);
        Aiguillage aiguillage = new Aiguillage("B",100,50);
        Gare c = new Gare("C","Gare C",200,100);
        Gare d = new Gare("D","Gare D",200,0);
        Segment s1 = new Segment("S1", a, aiguillage, 100);
        Segment s2 = new Segment("S2",aiguillage,c,100);
        Segment s3 = new Segment("S3", aiguillage,d,100);

        Itineraire itineraire = new Itineraire(List.of(s1, s2, s3));

        Signal sia = new Signal("si1", aiguillage);
        aiguillage.definirSorties(s2,s3);
        Segment segment = aiguillage.getSortieActive();
        System.out.println(segment);
        //aiguillage.basculer();

        if(sia.estVert()){
            System.out.println("Le feu est vert");
        }else{
            System.out.println("Le feu est rouge");
        }


        Train train = new Train("t1", 50.0, itineraire);
        System.out.println("S2 réserver par " + (s2.reservePar().isEmpty()? "rien" : s2.reservePar()));
        train.avancer(0.5);
        check(sia);

        System.out.println("S2 réserver par " + (s2.reservePar().isEmpty()? "rien" : s2.reservePar()));
        train.avancer(0.5);
        check(sia);

        System.out.println("S2 réserver par " + (s2.reservePar().isEmpty()? "rien" : s2.reservePar()));
        train.avancer(0.5);
        check(sia);

        train.avancer(0.5);
        check(sia);

        System.out.println("S2 réserver par " + (s2.reservePar().isEmpty()? "rien" : s2.reservePar()));


        System.out.println("Sortie active" + sia.getAiguillage().getSortieActive());

        check(sia);

    }

    public static void check(Signal sia){
        if(sia.estVert()){
            System.out.println("Le feu est vert");
        }else{
            System.out.println("Le feu est rouge");
        }
    }
}
