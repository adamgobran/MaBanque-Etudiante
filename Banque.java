/**
 * Agregation : la banque recoit des clients deja crees dans Main.
 * Un client peut exister sans la banque.
 */
public class Banque {

    private String nom;
    private Client[] clients;
    private int nbClients;

    public Banque(String nom) {
        this.nom = nom;
        this.clients = new Client[10];
        this.nbClients = 0;
    }

    public String getNom() {
        return nom;
    }

    public int getNbClients() {
        return nbClients;
    }

    // Agregation : le client est cree AILLEURS (dans Main), la banque le recoit
    public void ajouterClient(Client c) {
        if (nbClients >= clients.length) {
            System.out.println("Ajout refuse : la banque a deja " + clients.length + " clients (maximum).");
        } else {
            clients[nbClients] = c;
            nbClients++;
            System.out.println("Client " + c.getPrenom() + " " + c.getNom() + " ajoute a " + nom + ".");
        }
    }

    // Numero de 1 a nbClients pour l'utilisateur, case de 0 a nbClients - 1 dans le tableau
    public Client getClient(int numero) {
        if (numero < 1 || numero > nbClients) {
            return null;
        }
        return clients[numero - 1];
    }

    public void afficherClients() {
        System.out.println("=== " + nom + " : " + nbClients + " client(s) ===");
        if (nbClients == 0) {
            System.out.println("Aucun client.");
        }
        for (int i = 0; i < nbClients; i++) {
            System.out.print((i + 1) + ") ");
            clients[i].afficher();
        }
    }
}
