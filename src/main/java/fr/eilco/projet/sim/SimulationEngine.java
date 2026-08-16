package fr.eilco.projet.sim;

import fr.eilco.projet.model.Reseau;
import fr.eilco.projet.model.Train;

import java.util.List;

public class SimulationEngine {
    private Reseau res;
    public SimulationEngine(Reseau res){
        this. res = res;
    }

    public void step(double dt){
        List<Train> trains = this.res.getTrains();
        for (Train train:  trains){
            train.avancer(dt);
            //System.out.println(train);
        }
        //
        // System.out.println();
    }

}
