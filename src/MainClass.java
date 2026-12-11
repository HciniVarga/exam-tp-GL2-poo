public class MainClass {
    public static void main(String[] args) {
        ///         ===  CORRECTIONS DU CODE ETUDIANT ===
        // Erreur 1 : "MoyenPaiement m1 = new MoyenPaiement("Sami", 500);" -> impossible,
        // MoyenPaiement est abstraite. Remplace par des instances concretes.
        // Erreur 2 : "Remboursable r = new Remboursable();" -> impossible,
        // Remboursable est une interface. Remplace par une instance de CarteBancaire.
        // Erreur 3 : ordre des catch inversé. SoldeInsuffisantException est plus
        // specifique qu'Exception et doit etre attrapee en premier.

        ///         ===  TESTS DE PAIEMENT ===
        MoyenPaiement m2 = new CarteBancaire("Lina", 300, 200); // carte : plafond 200
        MoyenPaiement pf = new Portefeuille("Sami", 500);       // portefeuille : solde 500

        // Test 1 : paiement carte refuse (montant 250 > plafond 200)
        try {
            m2.payer(250);
        } catch (SoldeInsuffisantException e) {
            System.out.println("Solde insuffisant : " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Erreur generale : " + e.getMessage());
        }

        // Test 2 : paiement carte accepte (100 <= 200 et 100+2 <= 300)
        try {
            m2.payer(100);
        } catch (SoldeInsuffisantException e) {
            System.out.println("Solde insuffisant : " + e.getMessage());
        }

        // Test 3 : remboursement carte (seule la carte est remboursable)
        if (m2 instanceof Remboursable) {
            ((Remboursable) m2).rembourser(50);
            ((Remboursable) m2).afficherRecu();
        }

        // Test 4 : paiement portefeuille refuse (600 > 500)
        try {
            pf.payer(600);
        } catch (SoldeInsuffisantException e) {
            System.out.println("Solde insuffisant : " + e.getMessage());
        }

        // Test 5 : paiement portefeuille accepte (100 <= 500)
        try {
            pf.payer(100);
        } catch (SoldeInsuffisantException e) {
            System.out.println("Solde insuffisant : " + e.getMessage());
        }

        ///         ===  RESULTATS ===
        System.out.println("Nombre total de moyens de paiement crees : " + MoyenPaiement.nbPaiements);
    }
}
