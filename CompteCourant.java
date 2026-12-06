/**
 * CompteCourant : un Compte qui autorise un decouvert.
 * Heritage : un CompteCourant "est un" Compte.
 */
public class CompteCourant extends Compte {

    // static final : une constante, la meme pour tous les comptes courants
    public static final double SEUIL_ALERTE = 50.0;

    private double decouvertAutorise;

    public CompteCourant(double depotInitial, double decouvertAutorise) {
        super("Compte courant", depotInitial);   // appelle le constructeur de Compte
        if (decouvertAutorise < 0) {
            System.out.println("Decouvert negatif refuse : remplace par 0.");
            decouvertAutorise = 0;
        }
        this.decouvertAutorise = decouvertAutorise;
    }

    // Oui si le montant ne depasse pas solde + decouvert autorise
    @Override
    public boolean peutRetirer(double montant) {
        return montant <= getSolde() + decouvertAutorise;
    }

    @Override
    public void alerte() {
        if (getSolde() < 0) {
            System.out.printf("ALERTE : vous etes a decouvert. Il reste %.2f euros avant la limite.%n",
                    getSolde() + decouvertAutorise);
        } else if (getSolde() < SEUIL_ALERTE) {
            System.out.printf("ALERTE : solde bas (%.2f euros).%n", getSolde());
        }
    }

    @Override
    public void afficher() {
        super.afficher();   // affiche d'abord le nom et le solde (methode de Compte)
        System.out.printf("  Decouvert autorise : %.2f euros%n", decouvertAutorise);
    }
}
