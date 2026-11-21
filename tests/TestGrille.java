package tests;

import java.util.List;
import src.Cardinal;
import src.Cellule;
import src.CelluleOriente;
import src.Forme;
import src.Grille;
import src.Tapis;

public class TestGrille {
  public static void main(String[] args) {
      testConservationFormes();
      testTransportSurPlusieursEtapes();
      testOrdreInverse();
      testConflit();

      System.out.println("Tous les tests de Grille ont réussi.");
  }

  public static void testConservationFormes() {
      Grille grille = new Grille(3, 3);
      Tapis tapis1 = new Tapis(new Cellule(0, 0), Cardinal.OUEST, Cardinal.EST);
      Tapis tapis2 = new Tapis(new Cellule(1, 0), Cardinal.OUEST, Cardinal.EST);

      grille.ajouter(tapis1);
      grille.ajouter(tapis2);

      Forme forme = new Forme(1);
      tapis1.stocker_forme(forme);
      tapis1.ajouter_forme();

      List<Forme> formesAvant = grille.getFormesPresentes();
      grille.update();
      List<Forme> formesApres = grille.getFormesPresentes();

      if (formesAvant.size() != formesApres.size()
              || formesAvant.size() != 1
              || !formesAvant.containsAll(formesApres)
              || !formesApres.containsAll(formesAvant)) {
          throw new AssertionError("Les formes n'ont pas été conservées");
      }

      System.out.println("Conservation des formes réussie.");
  }

  public static void testTransportSurPlusieursEtapes() {
    Grille grille = new Grille(3, 1);

    Tapis c1 = new Tapis(
        new Cellule(0, 0),
        Cardinal.OUEST,
        Cardinal.EST
    );

    Tapis c2 = new Tapis(
        new Cellule(1, 0),
        Cardinal.OUEST,
        Cardinal.EST
    );

    Tapis c3 = new Tapis(
        new Cellule(2, 0),
        Cardinal.OUEST,
        Cardinal.EST
    );

    grille.ajouter(c1);
    grille.ajouter(c2);
    grille.ajouter(c3);

    Forme forme = new Forme(1);
    c1.stocker_forme(forme);
    c1.ajouter_forme();

    grille.update();
    if (c2.getForme() != forme) {
        throw new AssertionError("La forme doit atteindre le deuxième tapis");
    }

    grille.update();
    if (c3.getForme() != forme) {
        throw new AssertionError("La forme doit atteindre le dernier tapis");
    }

    grille.update();
    if (grille.getFormesPresentes().size() != 1
            || c3.getForme() != forme) {
        throw new AssertionError("La mise à jour ne doit ni perdre ni dupliquer la forme");
    }

    System.out.println("Transport sur plusieurs étapes réussi.");
  }
  public static void testOrdreInverse() {
    Grille grille = new Grille(3, 1);

    Tapis c1 = new Tapis(
        new Cellule(0, 0),
        Cardinal.OUEST,
        Cardinal.EST
    );

    Tapis c2 = new Tapis(
        new Cellule(1, 0),
        Cardinal.OUEST,
        Cardinal.EST
    );

    Tapis c3 = new Tapis(
        new Cellule(2, 0),
        Cardinal.OUEST,
        Cardinal.EST
    );

    grille.ajouter(c3);
    grille.ajouter(c2);
    grille.ajouter(c1);

    Forme forme = new Forme(1);
    c1.stocker_forme(forme);
    c1.ajouter_forme();

    grille.update();

    if (c2.getForme() != forme) {
        throw new AssertionError(
            "Le résultat doit être indépendant de l'ordre d'ajout"
        );
    }

    System.out.println("Indépendance de l'ordre réussie.");
  }
  public static void testConflit() {
    Grille grille = new Grille(3, 2);

    Tapis source1 = new Tapis(
        new Cellule(0, 0),
        Cardinal.EST,
        Cardinal.SUD
    );

    Tapis source2 = new Tapis(
        new Cellule(1, 1),
        Cardinal.NORD,
        Cardinal.NORD
    );

    Tapis destination = new Tapis(
        new Cellule(1, 0),
        Cardinal.SUD,
        Cardinal.EST
    );

    source1.getSorties()[0] =
        new CelluleOriente(destination.emplacement(), Cardinal.SUD);

    source2.getSorties()[0] =
        new CelluleOriente(destination.emplacement(), Cardinal.NORD);

    grille.ajouter(source1);
    grille.ajouter(source2);
    grille.ajouter(destination);

    source1.stocker_forme(new Forme(1));
    source1.ajouter_forme();

    source2.stocker_forme(new Forme(2));
    source2.ajouter_forme();

    grille.update();

    int nombreFormes =
        grille.getFormesPresentes().size();

    if (nombreFormes != 2) {
        throw new AssertionError(
            "Le nombre de formes doit être conservé après un conflit"
        );
    }

    System.out.println("Conflit vérifié.");
  }
}
