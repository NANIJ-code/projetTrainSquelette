package fr.eilco.projet.model;

public class TestReservation {
    public static void main(String[] args) {
        Gare a = new Gare("A", "Gare A", 0, 0);
        Gare b = new Gare("B", "Gare B", 3, 4);
        Segment s1 = new Segment("S1", a, b, 30);

        //Train train = new Train("t1", 50.0, itineraire);

        System.out.println(s1.reserver("t1"));
        System.out.println(s1.reserver("t2"));
        s1.liberer("t2");
        s1.liberer("t1");
    }
}
