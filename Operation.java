/**
 * Une Operation est une ligne de l'historique d'un compte.
 * Exemple : "Courses -150.00 euros".
 */
public class Operation {

    // Attributs : private, donc invisibles en dehors de cette classe (encapsulation)
    private String libelle;   // ce qui s'est passe : "Courses", "Depot initial"...
    private double montant;   // positif = entree d'argent, negatif = sortie d'argent

    // Constructeur : appele avec new Operation(...)
    public Operation(String libelle, double montant) {
        this.libelle = libelle;
        this.montant = montant;
    }

    // Aucun setter : une operation passee ne change plus.
    // Affiche l'operation sur une ligne. %+.2f : le signe + ou - et 2 decimales.
    public void afficher() {
        System.out.printf("%s %+.2f euros%n", libelle, montant);
    }
}
