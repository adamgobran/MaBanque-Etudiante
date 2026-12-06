/**
 * Cagnotte : un Compte d'epargne avec un objectif.
 * Heritage : une Cagnotte "est un" Compte. Pas de decouvert.
 */
public class Cagnotte extends Compte {

    private double objectif;

    public Cagnotte(String nom, double objectif) {
        super(nom, 0);   // une cagnotte commence toujours a 0 euro
        if (objectif <= 0) {
            System.out.println("Objectif refuse : il doit etre positif. Remplace par 1 euro.");
            objectif = 1;
        }
        this.objectif = objectif;
    }

    // Pourcentage de l'objectif deja atteint. Exemple : 50 sur 500 donne 10.
    public double pourcentage() {
        return getSolde() * 100 / objectif;
    }

    // Barre de 20 caracteres : chaque # vaut 5 %. Exemple : [##..................] 10 %
    public void afficherBarre() {
        double p = pourcentage();
        String barre = "[";
        for (int i = 0; i < 20; i++) {
            // la case i represente la tranche qui commence a i * 5 % : on la remplit si p la depasse
            if (i * 5 < p) {
                barre = barre + "#";
            } else {
                barre = barre + ".";
            }
        }
        barre = barre + "]";
        System.out.printf("%s %.0f %%%n", barre, p);   // %% affiche le signe %
    }

    // Pas de decouvert : on ne peut retirer que ce qu'il y a dans la cagnotte
    @Override
    public boolean peutRetirer(double montant) {
        return montant <= getSolde();
    }

    @Override
    public void alerte() {
        if (pourcentage() >= 100) {
            System.out.println("BRAVO : objectif atteint pour la cagnotte " + getNom() + " !");
        }
    }

    @Override
    public void afficher() {
        super.afficher();   // nom et solde (methode de Compte)
        System.out.printf("  Objectif : %.2f euros%n", objectif);
        System.out.print("  ");
        afficherBarre();
    }
}
