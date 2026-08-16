package fr.eilco.projet;

import fr.eilco.projet.model.*;
import fr.eilco.projet.sim.SimulationEngine;
import fr.eilco.projet.ui.ReseauView;
import java.util.List;
import javafx.animation.AnimationTimer;
import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ToolBar;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;

public class MainApp extends Application {


    @Override
    public void start(Stage stage) {
        Reseau reseau = new Reseau();
        Gare a = new Gare("A", "Gare A", 100, 300);
        Gare b = new Gare("B", "Gare B", 250, 180);
        Aiguillage c = new Aiguillage("C", 500, 180);
        Gare d = new Gare("D", "Gare D", 900, 300);
        Gare e = new Gare("E", "Gare E", 500, 500);
        reseau.ajouterNoeud(a);
        reseau.ajouterNoeud(b);
        reseau.ajouterNoeud(c);
        reseau.ajouterNoeud(d);
        reseau.ajouterNoeud(e);

        Segment s1 = new Segment("S1", a, b, 100.0);
        Segment s2 = new Segment("S2", b, c, 100.0);
        Segment s3 = new Segment("S3", c, d, 100.0);
        Segment s4 = new Segment("S4", c, e, 100.0);
        reseau.ajouterSegment(s1);
        reseau.ajouterSegment(s2);
        reseau.ajouterSegment(s3);
        reseau.ajouterSegment(s4);

        c.definirSorties(s3, s4);

        Train train1 = new Train("t1", 50.0, new Itineraire(List.of(s1, s2, s3)));
        reseau.ajouterTrain(train1);

        Train train2 = new Train("t2", 70.0, new Itineraire(List.of(s1, s2, s3)));
        final double departT2 = 4.0;

        SimulationEngine engine = new SimulationEngine(reseau);
        ReseauView view = new ReseauView(reseau);

        //Initialisation de la scene

        BorderPane root = new BorderPane();

        root.setCenter(view);

        class BoucleSimulation extends AnimationTimer {
            private long lastTime = 0;
            private double simTime = 0;
            private boolean t2Lance = false;

            @Override
            public void handle(long now) {
                if (lastTime == 0) {
                    lastTime = now;
                    return;
                }

                double dt = (now - lastTime) / 1_000_000_000.0;
                lastTime = now;

                simTime += dt;
                if (!t2Lance && simTime >= departT2) {
                    reseau.ajouterTrain(train2);
                    t2Lance = true;
                }

                engine.step(dt);
                view.redraw();
            }

            void relancer() {
                lastTime = 0;
                start();
            }
        }

        BoucleSimulation timer = new BoucleSimulation();

        Button btnSimulation = new Button("Démarrer");
        btnSimulation.setOnAction(ev -> {
            if ("Démarrer".equals(btnSimulation.getText())) {
                timer.relancer();
                btnSimulation.setText("Arrêter");
            } else {
                timer.stop();
                btnSimulation.setText("Démarrer");
            }
        });
        root.setTop(new ToolBar(btnSimulation));

        Scene scene = new Scene(root, 900, 600);
        stage.setTitle("Projet Réseau ferroviaire — JavaFX");
        stage.setScene(scene);
        stage.show();

        view.redraw();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
