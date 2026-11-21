package src;

public abstract class Convoyeur extends Machine {
    private final CelluleOriente[] entrees;
    private final CelluleOriente[] sorties;
    private Forme forme;
    private Forme stockage;

    protected Convoyeur(
            CelluleOriente[] entrees,
            CelluleOriente[] sorties
    ) {
        this.entrees = entrees;
        this.sorties = sorties;
    }

    @Override
    public boolean est_disponible() {
        return forme == null && stockage == null;
    }

    @Override
    public Machine destination() {
        if (sorties.length == 0
                || sorties[0] == null
                || sorties[0].getCellule() == null) {
            return null;
        }

        return sorties[0].getCellule().getMachine();
    }

    public void deplacer_forme() {
        if (forme == null) {
            ajouter_forme();
        }

        if (forme == null) {
            return;
        }

        Machine destination = destination();

        if (destination == null || !destination.est_disponible()) {
            return;
        }

        destination.stocker_forme(forme);
        destination.ajouter_forme();
        forme = null;
    }

    @Override
    public void extraire_forme() {
        forme = null;
    }

    @Override
    public void stocker_forme(Forme nouvelleForme) {
      if (stockage == null) {
          stockage = nouvelleForme;
      }
    }
   
    @Override
    public void ajouter_forme() {
        if (forme == null && stockage != null) {
            forme = stockage;
            stockage = null;
        }
    }
 
    @Override
    public Cellule emplacement() {
        if (entrees.length == 0
                || entrees[0] == null
                || entrees[0].getCellule() == null) {
            return null;
        }

        return entrees[0].getCellule();
    }

    public CelluleOriente[] getEntrees() {
        return entrees;
    }

    public CelluleOriente[] getSorties() {
        return sorties;
    }

    public Forme getForme() {
        return forme;
    }

    public Forme getStockage() {
        return stockage;
    }
}
