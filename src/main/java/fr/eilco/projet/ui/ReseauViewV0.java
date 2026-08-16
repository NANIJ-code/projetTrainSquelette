package fr.eilco.projet.ui;

import fr.eilco.projet.model.*;
import javafx.scene.canvas.Canvas;
import javafx.scene.canvas.GraphicsContext;
import javafx.scene.image.Image;
import javafx.scene.layout.Pane;


public class ReseauViewV0 extends Pane {

    private final Reseau reseau;
    private final Canvas canvas = new Canvas(900, 560);

    public ReseauViewV0(Reseau reseau) {
        this.reseau = reseau;
        getChildren().add(canvas);

        // Canvas adaptatif (pratique)
        canvas.widthProperty().bind(widthProperty());
        canvas.heightProperty().bind(heightProperty());
    }

    public void redraw() {

        Image imgLoco = loadImageOrNull("/images/loco.png");
        Image imgRail = loadImageOrNull("/images/rail_transparent.png");
        Image imgGare = loadImageOrNull("/images/clock_tower.png");

        GraphicsContext g = canvas.getGraphicsContext2D();
        g.clearRect(0, 0, canvas.getWidth(), canvas.getHeight());

        // 1) Segments : dessin simple par lignes
        for (Segment s : reseau.getSegments()) {
            /*g.strokeLine(
                    s.getExtremite1().getX(), s.getExtremite1().getY(),
                    s.getExtremite2().getX(), s.getExtremite2().getY()
            );*/

            double x1 = s.getExtremite1().getX();
            double x2 = s.getExtremite2().getX();
            double y1 = s.getExtremite1().getY();
            double y2 = s.getExtremite2().getY();
            double angle = Math.toDegrees(Math.atan2(y2-y1, x2-x1));

            g.save();
            g.translate((x1+x2)/2, (y1+y2)/2);
            g.rotate(angle);
            g.drawImage(imgRail, -s.longueur()/2, -12.5, s.longueur(), 25);
            g.restore();
        }

        // 2) Nœuds : petits cercles
        for (Noeud n : reseau.getNoeuds()) {
            double r = 25;
            g.drawImage(imgGare, n.getX() - r, n.getY() - r,2 * r, 2 * r);
            if(n instanceof Gare){
                Gare gare = (Gare) n;
                g.fillText(gare.getNom(),gare.getX() - 0.75*r, gare.getY() + 1.5*r);
            }
        }

        // 3) Trains : petits carrés (position interpolée sur le segment)
        for (Train t : reseau.getTrains()) {

            if(t.getCurrentSegment() == null || t.getCurrentSegment().longueur() == 0){
                continue;
            }

            final double width = imgLoco.getWidth();
            final double hight = imgLoco.getHeight();
            double scale = 0.25;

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
            g.translate(x, y);
            g.rotate(angle);

            g.drawImage(imgLoco, -width*scale/2, -hight*scale/2, width*scale, hight*scale);
            g.restore();

            g.fillText(t.getId(),x + 0.5*width, y + width);

        }
    }

    private Image loadImageOrNull(String path) {
        var is = getClass().getResourceAsStream(path);
        if (is == null) return null;
        return new Image(is);
    }
}

