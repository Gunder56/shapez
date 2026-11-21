package src;

import java.util.ArrayList;
import java.util.List;

public class Grille {
    private final Cellule[][] grille;
    private final List<Convoyeur> convoyeurs;

    public Grille(Cellule[][] grille) {
        if (grille == null) {
            throw new IllegalArgumentException("La grille ne peut pas être null");
        }
        this.grille = grille;
        this.convoyeurs = new ArrayList<>();
    }

    public Grille() {
        this(10, 10);
    }

    public Grille(int largeur, int hauteur) {
        if (largeur <= 0 || hauteur <= 0) {
            throw new IllegalArgumentException("La largeur et la hauteur doivent être positives");
        }

        grille = new Cellule[hauteur][largeur];
        for (int y = 0; y < hauteur; y++) {
            for (int x = 0; x < largeur; x++) {
                grille[y][x] = new Cellule(x, y);
            }
        }
        convoyeurs = new ArrayList<>();
    }

    private Cardinal oppose(Cardinal dir) {
        return switch (dir) {
            case NORD -> Cardinal.SUD;
            case SUD -> Cardinal.NORD;
            case EST -> Cardinal.OUEST;
            case OUEST -> Cardinal.EST;
        };
    }

    private boolean coordonneesValides(int x, int y) {
        return y >= 0 && y < grille.length && x >= 0 && x < grille[y].length;
    }

    private void recalculerSortie(Tapis tapis) {
        if (tapis.getSorties().length == 0) {
            return;
        }

        CelluleOriente sortie = tapis.getSorties()[0];
        if (sortie == null) {
            return;
        }

        Cardinal direction = sortie.getDirection();
        Cellule emplacement = tapis.emplacement();

        int destinationX = emplacement.getX();
        int destinationY = emplacement.getY();

        switch (direction) {
            case NORD -> destinationY--;
            case SUD -> destinationY++;
            case EST -> destinationX++;
            case OUEST -> destinationX--;
        }

        if (!coordonneesValides(destinationX, destinationY)) {
            tapis.getSorties()[0] = new CelluleOriente(null, direction);
            return;
        }

        Cellule celluleCible = grille[destinationY][destinationX];
        Machine voisin = celluleCible.getMachine();

        if (voisin instanceof Convoyeur convVoisin) {
            boolean entreeCompatible = false;
            for (CelluleOriente entree : convVoisin.getEntrees()) {
                if (entree != null && entree.getDirection() == oppose(direction)) {
                    entreeCompatible = true;
                    break;
                }
            }
            if (!entreeCompatible) {
                tapis.getSorties()[0] = new CelluleOriente(null, direction);
                return;
            }
        }

        tapis.getSorties()[0] = new CelluleOriente(celluleCible, direction);
    }

    public void ajouter(Tapis tapis) {
        if (tapis == null || tapis.emplacement() == null) {
            return;
        }

        int x = tapis.emplacement().getX();
        int y = tapis.emplacement().getY();

        if (!coordonneesValides(x, y) || grille[y][x].getMachine() != null) {
            return; // Emplacement invalide ou déjà occupé
        }

        grille[y][x].setMachine(tapis);
        recalculerSortie(tapis);

        if (!convoyeurs.contains(tapis)) {
            convoyeurs.add(tapis);
        }
    }

    public void update() {
        for (Convoyeur convoyeur : convoyeurs) {
            if (convoyeur instanceof Tapis tapis) {
                recalculerSortie(tapis);
            }
            convoyeur.ajouter_forme();
        }

        List<Convoyeur> convoyeursAvecForme = new ArrayList<>();
        for (Convoyeur convoyeur : convoyeurs) {
            if (convoyeur.getForme() != null) {
                convoyeursAvecForme.add(convoyeur);
            }
        }

        for (Convoyeur convoyeur : convoyeursAvecForme) {
            Machine destination = convoyeur.destination();
            if (destination != null && destination.est_disponible()) {
                destination.stocker_forme(convoyeur.getForme());
                destination.ajouter_forme();
                convoyeur.extraire_forme();
            }
        }

        for (Convoyeur convoyeur : convoyeursAvecForme) {
            convoyeur.ajouter_forme();
        }
    }

    public List<Forme> getFormesPresentes() {
        List<Forme> formes = new ArrayList<>();
        for (Convoyeur convoyeur : convoyeurs) {
            if (convoyeur.getForme() != null) {
                formes.add(convoyeur.getForme());
            }
            if (convoyeur.getStockage() != null) {
                formes.add(convoyeur.getStockage());
            }
        }
        return formes;
    }
}

