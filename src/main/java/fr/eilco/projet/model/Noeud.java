package fr.eilco.projet.model;

public abstract class Noeud {
    private String id;
    private float x;
    private float y;

    public Noeud(String id, float x, float y) {
        this.id = id;
        this.x = x;
        this.y = y;
    }

    public void setId(String id) {
        this.id = id;
    }

    public void setX(float x) {
        this.x = x;
    }

    public void setY(float y) {
        this.y = y;
    }

    public String getId() {
        return id;
    }

    public float getX() {
        return x;
    }

    public float getY() {
        return y;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Noeud)) return false;
        return this.id.equals(((Noeud) obj).id);
    }

    @Override
    public int hashCode() {
        return id.hashCode();
    }
}
