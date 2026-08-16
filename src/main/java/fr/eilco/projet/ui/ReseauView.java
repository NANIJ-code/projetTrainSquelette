package fr.eilco.projet.ui;

import fr.eilco.projet.model.*;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;


public class ReseauView extends Pane {

    private final Reseau reseau;
    private final Canvas canvas = new Canvas(900, 560);
    private final Image imgLoco = loadImageOrNull("/images/loco.png");
    private final Image imgRail = loadImageOrNull("/images/rail_transparent.png");
    private final Image imgGare = loadImageOrNull("/images/clock_tower.png");

    public ReseauView(Reseau reseau) {
        this.reseau = reseau;
        getChildren().add(canvas);

        canvas.widthProperty().bind(widthProperty());
        canvas.heightProperty().bind(heightProperty());
        canvas.setOnMouseClicked(e -> handleClick(e.getX(), e.getY()));
    }

    private void handleClick(double mx, double my) {
        for (Noeud n : reseau.getNoeuds()) {
            if (n instanceof Aiguillage) {
                double dx = mx - n.getX();
                double dy = my - n.getY();
                if (Math.sqrt(dx * dx + dy * dy) <= 25) {
                    ((Aiguillage) n).basculer();
                    redraw();
                }
            }
        }
    }

    public void redraw() {

        GraphicsContext g = canvas.getGraphicsContext2D();
        g.clearRect(0, 0, canvas.getWidth(), canvas.getHeight());

        // 1) Segments : dessin simple par lignes
        for (Segment s : reseau.getSegments()) {

            double x1 = s.getExtremite1().getX();
            double x2 = s.getExtremite2().getX();
            double y1 = s.getExtremite1().getY();
            double y2 = s.getExtremite2().getY();
            double angle = Math.toDegrees(Math.atan2(y2-y1, x2-x1));

            g.save();
            g.translate((x1+x2)/2, (y1+y2)/2);
            g.rotate(angle);
            g.drawImage(imgRail, -s.longueur()/2, -12.5, s.longueur(), 25);
            //g.drawImage(imgRail, x1, y1, s.longueur(), 25);
            g.restore();

            g.setStroke((s.estLibre())? Color.GREEN : Color.RED);
            g.setLineWidth(2);

            g.strokeLine(
                    s.getExtremite1().getX(), s.getExtremite1().getY(),
                    s.getExtremite2().getX(), s.getExtremite2().getY()
            );

        }

        // 2) Nœuds : petits cercles
        for (Noeud n : reseau.getNoeuds()) {
            double r = 25;
            g.drawImage(imgGare, n.getX() - r, n.getY() - r,2 * r, 2 * r);
            if(n instanceof Gare){
                Gare gare = (Gare) n;
                g.fillText(gare.getNom(),gare.getX() - 0.75*r, gare.getY() + 1.5*r);
            }
            if(n instanceof Aiguillage){
                Aiguillage aig = (Aiguillage) n;
                Segment active = aig.getSortieActive();
                if(active != null && active.getExtremite1() != null && active.getExtremite2() != null){
                    g.setStroke(Color.DEEPSKYBLUE);
                    g.setLineWidth(5);
                    g.strokeLine(active.getExtremite1().getX(), active.getExtremite1().getY(),
                            active.getExtremite2().getX(), active.getExtremite2().getY());
                }
            }
            if(n instanceof Signal){
                g.setFill(Color.ORANGE);
                g.fillOval(n.getX() - r/2 + 2.5, n.getY() - r/2, r-5, r-5);

                g.setStroke(Color.BLACK);
                g.setLineWidth(2);
                g.strokeOval(n.getX() - r/2 + 2.5, n.getY() - r/2, r-5, r-5);
                //g.setFill
                //g.fillOval(n.getX() - r, n.getY() - r, r-5, r-5);
            }

        }

        // 3) Trains : petits carrés (position interpolée sur le segment)
        for (Train t : reseau.getTrains()) {

            if(t.getCurrentSegment() == null || t.getCurrentSegment().longueur() == 0){
                continue;
            }

            final double width = 60;
            final double hight = 40;

            double x1 = t.getCurrentSegment().getExtremite1().getX();
            double y1 = t.getCurrentSegment().getExtremite1().getY();

            double x2 = t.getCurrentSegment().getExtremite2().getX();
            double y2 = t.getCurrentSegment().getExtremite2().getY();

            double s = t.getCurrentIndex();
            double u = s/t.getCurrentSegment().longueur();

            double x = x1 * (1 - u) + x2 * u;
            double y = y1 * (1 - u) + y2 * u;

            double angle = Math.toDegrees(Math.atan2(y2-y1, x2-x1));


            g.save();
            g.translate(x + width/2, y + hight/2);
            g.rotate(angle);
            //g.drawImage(imgLoco, x, y, width, hight);
            g.drawImage(imgLoco, -width/2, -hight/2, width, hight);
            g.restore();

            //g.fillRect(x, y, width, width);


            g.fillText(t.getId(),x + 0.5*width, y + width);

        }
    }

    private Image loadImageOrNull(String path) {
        var is = getClass().getResourceAsStream(path);
        if (is == null) return null;
        return new Image(is);
    }
}

