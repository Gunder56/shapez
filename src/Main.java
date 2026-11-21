package src;

public class Main {
  public static void main(String[] args) {
      System.out.println("=== Démarrage de la simulation Shapez ===");

      // Création d'une grille de 4x2
      Grille grille = new Grille(4, 2);

      // Création d'une ligne de tapis : (0,0) -> (1,0) -> (2,0) -> (3,0)
      Tapis t1 = new Tapis(new Cellule(0, 0), Cardinal.OUEST, Cardinal.EST);
      Tapis t2 = new Tapis(new Cellule(1, 0), Cardinal.OUEST, Cardinal.EST);
      Tapis t3 = new Tapis(new Cellule(2, 0), Cardinal.OUEST, Cardinal.EST);
      Tapis t4 = new Tapis(new Cellule(3, 0), Cardinal.OUEST, Cardinal.EST);

      grille.ajouter(t1);
      grille.ajouter(t2);
      grille.ajouter(t3);
      grille.ajouter(t4);

      // Injection de deux formes à l'entrée du circuit
      Forme f1 = new Forme(101);
      Forme f2 = new Forme(102);

      t1.stocker_forme(f1);
      t1.ajouter_forme();

      System.out.println("\n--- État initial (Tick 0) ---");
      afficherLigne(t1, t2, t3, t4);

      // Simulation sur 5 ticks
      for (int tick = 1; tick <= 5; tick++) {
          grille.update();

          // Au tick 1, on insère une deuxième forme sur le premier tapis désormais libre
          if (tick == 1 && t1.est_disponible()) {
              t1.stocker_forme(f2);
              t1.ajouter_forme();
          }

          System.out.println("\n--- Tick " + tick + " ---");
          afficherLigne(t1, t2, t3, t4);
      }

      System.out.println("\nFormes totales présentes sur la grille : " + grille.getFormesPresentes().size());
  }

  private static void afficherLigne(Tapis... tapis) {
      StringBuilder sb = new StringBuilder();
      for (Tapis t : tapis) {
          if (t.getForme() != null) {
              sb.append("[Forme #").append(t.getForme().getId()).append("] -> ");
          } else {
              sb.append("[   vide   ] -> ");
          }
      }
      sb.append("FIN");
      System.out.println(sb);
  }
}

