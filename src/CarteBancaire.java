// CORRECTION : CarteBancaire extends MoyenPaiement implements Remboursable.
// - Le constructeur appelle super(titulaire, solde) (erreur etudiante : appel manque).
// - calculerFrais est public (override d'une methode abstraite publique).
// - payer verifie : montant > plafond OU montant + frais > solde
//   (erreur etudiante : condition manquait les frais et etait tronquée).
// - Implémente rembourser() et afficherRecu() de l'interface Remboursable.
public class CarteBancaire extends MoyenPaiement implements Remboursable {
    private double plafond;

    public CarteBancaire(String titulaire, double solde, double plafond) {
        super(titulaire, solde); // CORRECTION : appel du constructeur de MoyenPaiement
        this.plafond = plafond;
    }

    @Override
    public double calculerFrais(double montant) {
        return montant * 0.02; // frais = 2 % du montant
    }

    @Override
    public void payer(double montant) throws SoldeInsuffisantException {
        double frais = calculerFrais(montant);
        // CORRECTION : refusal si montant > plafond OU montant + frais > solde
        if (montant > plafond || (montant + frais) > getSolde()) {
            throw new SoldeInsuffisantException(
                "Paiement refuse pour " + getTitulaire() +
                " (montant=" + montant + ", frais=" + frais + ", plafond=" + plafond + ", solde=" + getSolde() + ")");
        }
        setSolde(getSolde() - montant - frais);
        System.out.println("Paiement de " + montant + " DT effectue par " + getTitulaire()
            + " (frais " + frais + " DT). Nouveau solde : " + getSolde() + " DT");
    }

    @Override
    public void rembourser(double montant) {
        // Seule la carte bancaire est remboursable (contrat Remboursable)
        double rembourse = montant * TAUX_REMBOURSEMENT;
        setSolde(getSolde() + rembourse);
        System.out.println("Remboursement de " + rembourse + " DT credite sur la carte de "
            + getTitulaire() + " (taux " + TAUX_REMBOURSEMENT + "). Nouveau solde : " + getSolde() + " DT");
    }

    @Override
    public void afficherRecu() {
        System.out.println("=== RECU CARTE BANCAIRE ===");
        System.out.println("Titulaire : " + getTitulaire());
        System.out.println("Plafond : " + plafond + " DT");
        System.out.println("Solde : " + getSolde() + " DT");
        System.out.println("===========================");
    }
}
