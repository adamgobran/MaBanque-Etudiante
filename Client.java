/**
 * Client : une personne qui possede au maximum 5 comptes :
 * UN SEUL compte courant et plusieurs cagnottes.
 * Composition : le client cree lui meme ses comptes avec new.
 */
public class Client {

    private String nom;
    private String prenom;
    private Compte[] comptes;            // tableau de type parent : il accepte CompteCourant et Cagnotte
    private int nbComptes;
    private boolean aUnCompteCourant;    // devient true quand le compte courant est ouvert

    public Client(String nom, String prenom) {
        this.nom = nom;
        this.prenom = prenom;
        this.comptes = new Compte[5];
        this.nbComptes = 0;
        this.aUnCompteCourant = false;
    }

    public String getNom() {
        return nom;
    }

    public String getPrenom() {
        return prenom;
    }

    public int getNbComptes() {
        return nbComptes;
    }

    private boolean comptesPleins() {
        return nbComptes >= comptes.length;
    }

    public void ouvrirCompteCourant(double depot, double decouvert) {
        if (aUnCompteCourant) {
            System.out.println("Ouverture refusee : " + prenom + " a deja un compte courant.");
        } else if (comptesPleins()) {
            System.out.println("Ouverture refusee : " + prenom + " a deja " + comptes.length + " comptes (maximum).");
        } else {
            comptes[nbComptes] = new CompteCourant(depot, decouvert);   // composition
            nbComptes++;
            aUnCompteCourant = true;
            System.out.println("Compte courant ouvert pour " + prenom + ".");
        }
    }

    public void ouvrirCagnotte(String nomCagnotte, double objectif) {
        if (comptesPleins()) {
            System.out.println("Ouverture refusee : " + prenom + " a deja " + comptes.length + " comptes (maximum).");
        } else {
            comptes[nbComptes] = new Cagnotte(nomCagnotte, objectif);   // composition
            nbComptes++;
            System.out.println("Cagnotte " + nomCagnotte + " ouverte pour " + prenom + ".");
        }
    }

    // L'utilisateur compte a partir de 1, le tableau a partir de 0 : d'ou le "numero - 1"
    public Compte getCompte(int numero) {
        if (numero < 1 || numero > nbComptes) {
            return null;   // null : "aucun compte"
        }
        return comptes[numero - 1];
    }

    public void afficher() {
        System.out.println("Client : " + prenom + " " + nom + " (" + nbComptes + " compte(s))");
        if (nbComptes == 0) {
            System.out.println("  Aucun compte.");
        }
        for (int i = 0; i < nbComptes; i++) {
            System.out.print("  " + (i + 1) + ") ");
            comptes[i].afficher();   // polymorphisme : la bonne version de afficher()
        }
    }
}
