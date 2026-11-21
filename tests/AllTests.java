package tests;

public class AllTests {
    public static void main(String[] args) {
        System.out.println("=== Lancement de la suite de tests ===");

        TestForme.main(args);
        TestCellule.main(args);
        TestCelluleOrientee.main(args);
        TestTapis.main(args);
        TestConvoyeur.main(args);
        TestGrille.main(args);
        TestFirstPart.main(args);

        System.out.println("=== SUCCÈS : Tous les tests sont passés ! ===");
    }
}

