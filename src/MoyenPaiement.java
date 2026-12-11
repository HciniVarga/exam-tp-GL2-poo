// CORRECTION : MoyenPaiement est une classe abstraite (jamais instanciee directement).
// - titulaire et solde sont prives (encapsulation, pas exposes en public).
// - nbPaiements est static (compteur partage par tous les objets).
// - calculerFrais est abstraite (chaque sous-classe la defini a sa maniere).
// - payer est abstraite (chaque moyen de paiement a sa propre logique de refus).
public abstract class MoyenPaiement {
    private String titulaire;
    private double solde;
    public static int nbPaiements = 0;

    public MoyenPaiement(String titulaire, double solde) {
        this.titulaire = titulaire;
        this.solde = solde;
        MoyenPaiement.nbPaiements++;
    }

    public String getTitulaire() {
        return titulaire;
    }

    public double getSolde() {
        return solde;
    }

    protected void setSolde(double solde) {
        this.solde = solde;
    }

    public abstract double calculerFrais(double montant);
    public abstract void payer(double montant) throws SoldeInsuffisantException;
}
