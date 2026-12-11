// CORRECTION : Portefeuille extends MoyenPaiement (seulement).
// - Pas "implements MoyenPaiement" (MoyenPaiement est une classe -> extends).
// - Pas Remboursable (seule CarteBancaire est remboursable selon le cahier).
// - Aucun attribut propre : titulaire et solde herites de MoyenPaiement (prives, accessibles via getters/setSolde).
// - calculerFrais retourne 0 (sans frais).
public class Portefeuille extends MoyenPaiement {
    public Portefeuille(String titulaire, double solde) {
        super(titulaire, solde);
    }

    @Override
    public double calculerFrais(double montant) {
        return 0; // portefeuille : sans frais
    }

    @Override
    public void payer(double montant) throws SoldeInsuffisantException {
        // CORRECTION : refusal si montant > solde (pas de plafond, pas de frais)
        if (montant > getSolde()) {
            throw new SoldeInsuffisantException(
                "Paiement refuse pour " + getTitulaire() +
                " (montant=" + montant + " > solde=" + getSolde() + ")");
        }
        setSolde(getSolde() - montant);
        System.out.println("Paiement de " + montant + " DT effectue par " + getTitulaire()
            + " (portefeuille, sans frais). Nouveau solde : " + getSolde() + " DT");
    }
}
