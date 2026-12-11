// CORRECTION : interface Remboursable.
// - TAUX_REMBOURSEMENT est une constante : implicitement public static final
//   (le modificateur private etait une erreur de conception et de compilation).
// - rembourser(double montant) est abstraite (pas de corps sans le mot-cle default).
// - afficherRecu() est abstraite.
public interface Remboursable {
    double TAUX_REMBOURSEMENT = 0.9;
    void rembourser(double montant);
    void afficherRecu();
}
