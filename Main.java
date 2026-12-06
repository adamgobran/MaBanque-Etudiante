import java.util.Scanner;

/**
 * Main : le programme MaBanque Etudiante avec son menu.
 * Le menu tourne dans une boucle do while, avec un switch sur le choix.
 */
public class Main {

    // static : une seule banque et un seul Scanner, utilises par toutes les methodes de Main
    private static Scanner sc = new Scanner(System.in);
    private static Banque banque = new Banque("MaBanque Etudiante");

    public static void main(String[] args) {
        int choix;
        do {
            afficherMenu();
            choix = lireEntier("Votre choix : ");
            System.out.println();
            switch (choix) {
                case 1:
                    creerClient();
                    break;
                case 2:
                    ouvrirCompteCourant();
                    break;
                case 3:
                    ouvrirCagnotte();
                    break;
                case 4:
                    banque.afficherClients();
                    break;
                case 5:
                    deposer();
                    break;
                case 6:
                    retirer();
                    break;
                case 7:
                    verser();
                    break;
                case 8:
                    afficherHistorique();
                    break;
                case 9:
                    afficherTotalDepense();
                    break;
                case 0:
                    System.out.println("Au revoir !");
                    break;
                default:
                    System.out.println("Choix invalide : tapez un nombre entre 0 et 9.");
            }
        } while (choix != 0);
        sc.close();
    }

    // ==================== Le menu ====================

    private static void afficherMenu() {
        System.out.println();
        System.out.println("=== " + banque.getNom() + " ===");
        System.out.println("1. Creer un client");
        System.out.println("2. Ouvrir un compte courant");
        System.out.println("3. Ouvrir une cagnotte");
        System.out.println("4. Afficher les clients et leurs comptes");
        System.out.println("5. Deposer");
        System.out.println("6. Retirer (payer)");
        System.out.println("7. Verser vers un autre compte");
        System.out.println("8. Historique d'un compte");
        System.out.println("9. Total depense d'un compte");
        System.out.println("0. Quitter");
    }

    // ==================== Les actions du menu ====================

    private static void creerClient() {
        String nom = lireTexte("Nom : ");
        String prenom = lireTexte("Prenom : ");
        Client c = new Client(nom, prenom);   // le client est cree ICI...
        banque.ajouterClient(c);              // ...puis donne a la banque (agregation)
    }

    private static void ouvrirCompteCourant() {
        Client c = choisirClient();
        if (c == null) {
            return;
        }
        double depot = lireMontant("Depot initial : ");
        double decouvert = lireMontant("Decouvert autorise : ");
        c.ouvrirCompteCourant(depot, decouvert);
    }

    private static void ouvrirCagnotte() {
        Client c = choisirClient();
        if (c == null) {
            return;
        }
        String nom = lireTexte("Nom de la cagnotte : ");
        double objectif = lireMontant("Objectif : ");
        c.ouvrirCagnotte(nom, objectif);
    }

    private static void deposer() {
        Compte compte = choisirUnCompte();
        if (compte != null) {
            double montant = lireMontant("Montant a deposer : ");
            compte.deposer(montant);   // surcharge : version a 1 parametre
        }
    }

    private static void retirer() {
        Compte compte = choisirUnCompte();
        if (compte != null) {
            double montant = lireMontant("Montant a retirer : ");
            String libelle = lireTexte("Libelle (exemple : Courses) : ");
            compte.retirer(montant, libelle);
        }
    }

    private static void verser() {
        Client c = choisirClient();
        if (c == null) {
            return;
        }
        if (c.getNbComptes() < 2) {
            System.out.println("Il faut au moins 2 comptes pour faire un versement.");
            return;
        }
        Compte depart = choisirCompte(c, "Compte de depart : ");
        if (depart == null) {
            return;
        }
        Compte arrivee = choisirCompte(c, "Compte d'arrivee : ");
        if (arrivee == null) {
            return;
        }
        double montant = lireMontant("Montant a verser : ");
        depart.virement(arrivee, montant);
    }

    private static void afficherHistorique() {
        Compte compte = choisirUnCompte();
        if (compte != null) {
            compte.afficherHistorique();
        }
    }

    private static void afficherTotalDepense() {
        Compte compte = choisirUnCompte();
        if (compte != null) {
            compte.afficherTotalDepense();
        }
    }

    // ==================== Choisir un client ou un compte ====================

    // Choisit d'abord un client, puis un de ses comptes. Renvoie le compte, ou null
    private static Compte choisirUnCompte() {
        Client c = choisirClient();
        if (c == null) {
            return null;
        }
        return choisirCompte(c, "Numero du compte : ");
    }

    // Affiche la liste numerotee des clients et renvoie celui choisi, ou null
    private static Client choisirClient() {
        if (banque.getNbClients() == 0) {
            System.out.println("Aucun client. Creez d'abord un client (choix 1).");
            return null;
        }
        for (int i = 1; i <= banque.getNbClients(); i++) {
            Client c = banque.getClient(i);
            System.out.println(i + ") " + c.getPrenom() + " " + c.getNom());
        }
        int numero = lireEntier("Numero du client : ");
        Client choisi = banque.getClient(numero);
        if (choisi == null) {
            System.out.println("Client introuvable.");
        }
        return choisi;
    }

    // Affiche la liste numerotee des comptes du client et renvoie celui choisi, ou null
    private static Compte choisirCompte(Client c, String message) {
        if (c.getNbComptes() == 0) {
            System.out.println(c.getPrenom() + " n'a aucun compte. Ouvrez d'abord un compte (choix 2 ou 3).");
            return null;
        }
        for (int i = 1; i <= c.getNbComptes(); i++) {
            Compte compte = c.getCompte(i);
            System.out.printf("%d) %s : %.2f euros%n", i, compte.getNom(), compte.getSolde());
        }
        int numero = lireEntier(message);
        Compte choisi = c.getCompte(numero);
        if (choisi == null) {
            System.out.println("Compte introuvable.");
        }
        return choisi;
    }

    // ==================== Saisie protegee ====================

    // Redemande tant que l'utilisateur ne tape pas un nombre entier
    private static int lireEntier(String message) {
        System.out.print(message);
        while (!sc.hasNextInt()) {
            sc.nextLine();   // on jette la mauvaise saisie
            System.out.print("Ce n'est pas un nombre entier. " + message);
        }
        int valeur = sc.nextInt();
        sc.nextLine();       // on vide la fin de ligne (piege nextInt puis nextLine)
        return valeur;
    }

    // Redemande tant que l'utilisateur ne tape pas un nombre
    private static double lireMontant(String message) {
        System.out.print(message);
        while (!sc.hasNextDouble()) {
            sc.nextLine();
            System.out.print("Ce n'est pas un montant valide. " + message);
        }
        double valeur = sc.nextDouble();
        sc.nextLine();
        return valeur;
    }

    // Redemande tant que le texte est vide
    private static String lireTexte(String message) {
        System.out.print(message);
        String texte = sc.nextLine().trim();   // trim() enleve les espaces au debut et a la fin
        while (texte.isEmpty()) {
            System.out.print("Le texte ne peut pas etre vide. " + message);
            texte = sc.nextLine().trim();
        }
        return texte;
    }
}
