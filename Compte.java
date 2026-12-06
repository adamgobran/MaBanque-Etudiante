/**
 * Compte : classe ABSTRAITE.
 * Un compte est toujours soit un CompteCourant, soit une Cagnotte.
 * On ne peut donc pas ecrire new Compte(...).
 */
public abstract class Compte {

    private String nom;
    private double solde;
    private Operation[] operations;   // l'historique
    private int nbOperations;         // nombre de cases deja remplies
    private double totalDepense;      // somme de tout l'argent depense (retraits)

    public Compte(String nom, double depotInitial) {
        this.nom = nom;
        this.operations = new Operation[50];   // composition : le compte cree son tableau
        this.nbOperations = 0;
        this.totalDepense = 0;
        if (depotInitial < 0) {
            System.out.println("Depot initial negatif refuse : remplace par 0.");
            depotInitial = 0;
        }
        this.solde = depotInitial;
        if (depotInitial > 0) {
            ajouterOperation("Depot initial", depotInitial);
        }
    }

    // ---------- Accesseurs ----------

    public String getNom() {
        return nom;
    }

    public double getSolde() {
        return solde;
    }

    // protected : seules les sous classes (et Compte) peuvent changer le solde directement
    protected void setSolde(double solde) {
        this.solde = solde;
    }

    // ---------- Methode interne ----------

    // private : sert seulement a l'interieur de Compte
    private void ajouterOperation(String libelle, double montant) {
        operations[nbOperations] = new Operation(libelle, montant);
        nbOperations++;
    }

    // public : le virement l'utilise aussi sur le compte destination
    public boolean historiquePlein() {
        return nbOperations >= operations.length;
    }

    // ---------- Depot (surcharge : 2 versions) ----------

    public void deposer(double montant, String libelle) {
        if (montant <= 0) {
            System.out.println("Depot refuse : le montant doit etre positif.");
        } else if (historiquePlein()) {
            System.out.println("Depot refuse : l'historique est plein.");
        } else {
            setSolde(solde + montant);
            ajouterOperation(libelle, montant);
            System.out.printf("Depot accepte : %s %.2f euros. Nouveau solde : %.2f euros%n",
                    libelle, montant, solde);
            alerte();
        }
    }

    public void deposer(double montant) {
        deposer(montant, "Depot");
    }

    // ---------- Retrait ----------

    // Renvoie true si le retrait est accepte : le virement a besoin de le savoir
    public boolean retirer(double montant, String libelle) {
        if (montant <= 0) {
            System.out.println("Retrait refuse : le montant doit etre positif.");
            return false;
        }
        if (historiquePlein()) {
            System.out.println("Retrait refuse : l'historique est plein.");
            return false;
        }
        // peutRetirer() est abstraite : c'est la sous classe qui decide (polymorphisme)
        if (!peutRetirer(montant)) {
            System.out.printf("Retrait refuse : %.2f euros depasse ce que ce compte autorise.%n",
                    montant);
            return false;
        }
        setSolde(solde - montant);
        ajouterOperation(libelle, -montant);
        totalDepense = totalDepense + montant;
        System.out.printf("Retrait accepte : %s %.2f euros. Nouveau solde : %.2f euros%n",
                libelle, montant, solde);
        alerte();
        return true;
    }

    // ---------- Virement (association : ce compte UTILISE un autre compte) ----------

    public void virement(Compte destination, double montant) {
        System.out.printf("Virement de %.2f euros : %s vers %s%n",
                montant, getNom(), destination.getNom());
        if (destination.historiquePlein()) {
            System.out.println("Virement refuse : l'historique du compte destination est plein.");
        } else if (retirer(montant, "Virement vers " + destination.getNom())) {
            // On ne depose sur la destination QUE si le retrait a reussi
            destination.deposer(montant, "Virement depuis " + getNom());
            // Mettre de l'argent de cote n'est pas une depense : on l'enleve du total
            totalDepense = totalDepense - montant;
        }
    }

    // ---------- Total depense ----------

    public void afficherTotalDepense() {
        System.out.printf("Total depense sur %s : %.2f euros%n", nom, totalDepense);
    }

    // ---------- Affichage ----------

    public void afficherHistorique() {
        System.out.println("Historique de " + nom + " :");
        if (nbOperations == 0) {
            System.out.println("  Aucune operation.");
        }
        for (int i = 0; i < nbOperations; i++) {
            System.out.print("  ");
            operations[i].afficher();
        }
    }

    public void afficher() {
        System.out.printf("%s : %.2f euros%n", nom, solde);
    }

    // ---------- Methodes abstraites (sans corps) ----------

    public abstract boolean peutRetirer(double montant);

    public abstract void alerte();
}
