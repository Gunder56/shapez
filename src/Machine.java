package src;

public abstract class Machine {
    public abstract boolean est_disponible();
    public abstract void stocker_forme(Forme forme);
    public abstract void ajouter_forme();
    public abstract Machine destination();
    public abstract void extraire_forme();
    public abstract Cellule emplacement();
}
