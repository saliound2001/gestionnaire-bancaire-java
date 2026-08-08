import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

// 1. CLASSE COMPTE BANCAIRE
class CompteBancaire {
    private String numeroCompte;
    private double solde;

    public CompteBancaire(String numeroCompte, double soldeInitial) {
        this.numeroCompte = numeroCompte;
        this.solde = soldeInitial;
    }

    public String getNumeroCompte() {
        return numeroCompte;
    }

    public double getSolde() {
        return solde;
    }

    public void deposer(double montant) {
        if (montant > 0) {
            solde += montant;
            System.out.println("Dépôt de " + montant + " FCFA effectué sur le compte " + numeroCompte);
        } else {
            System.out.println("Erreur : Le montant doit être positif.");
        }
    }

    public boolean retirer(double montant) {
        if (montant > 0 && montant <= solde) {
            solde -= montant;
            System.out.println("Retrait de " + montant + " FCFA effectué du compte " + numeroCompte);
            return true;
        } else {
            System.out.println("Erreur : Solde insuffisant ou montant invalide.");
            return false;
        }
    }
}

// 2. CLASSE CLIENT (Utilise et contient la classe CompteBancaire)
class Client {
    private String idClient;
    private String nom;
    private List<CompteBancaire> comptes;

    public Client(String idClient, String nom) {
        this.idClient = idClient;
        this.nom = nom;
        this.comptes = new ArrayList<>();
    }

    public String getIdClient() {
        return idClient;
    }

    public String getNom() {
        return nom;
    }

    public List<CompteBancaire> getComptes() {
        return comptes;
    }

    public void ajouterCompte(CompteBancaire compte) {
        comptes.add(compte);
        System.out.println("Compte " + compte.getNumeroCompte() + " ajouté au client " + nom);
    }

    public CompteBancaire chercherCompte(String numeroCompte) {
        for (CompteBancaire c : comptes) {
            if (c.getNumeroCompte().equalsIgnoreCase(numeroCompte)) {
                return c;
            }
        }
        return null;
    }

    public void afficherDetails() {
        System.out.println("\n--- Client : " + nom + " (ID: " + idClient + ") ---");
        if (comptes.isEmpty()) {
            System.out.println("  Aucun compte associé.");
        } else {
            for (CompteBancaire c : comptes) {
                System.out.println("  - Compte N°: " + c.getNumeroCompte() + " | Solde: " + c.getSolde() + " FCFA");
            }
        }
    }
}

// 3. CLASSE PRINCIPALE (Utilise Client et CompteBancaire)
public class GestionnaireBancaire {
    private List<Client> listeClients = new ArrayList<>();

    public void ajouterClient(Client client) {
        listeClients.add(client);
        System.out.println("Client " + client.getNom() + " enregistré.");
    }

    public Client chercherClient(String idClient) {
        for (Client c : listeClients) {
            if (c.getIdClient().equalsIgnoreCase(idClient)) {
                return c;
            }
        }
        return null;
    }

    public static void main(String[] args) {
        GestionnaireBancaire gestionnaire = new GestionnaireBancaire();
        Scanner scanner = new Scanner(System.in);
        int choix;

        do {
            System.out.println("\n===== GESTIONNAIRE BANCAIRE =====");
            System.out.println("1. Créer un client");
            System.out.println("2. Créer un compte bancaire pour un client");
            System.out.println("3. Effectuer un dépôt");
            System.out.println("4. Effectuer un retrait");
            System.out.println("5. Afficher les comptes d'un client");
            System.out.println("6. Quitter");
            System.out.print("Choisissez une option : ");
            
            choix = scanner.nextInt();
            scanner.nextLine(); // Consommer le retour à la ligne

            switch (choix) {
                case 1:
                    System.out.print("ID du client : ");
                    String id = scanner.nextLine();
                    System.out.print("Nom du client : ");
                    String nom = scanner.nextLine();
                    gestionnaire.ajouterClient(new Client(id, nom));
                    break;

                case 2:
                    System.out.print("ID du client existant : ");
                    String idC = scanner.nextLine();
                    Client clientExist = gestionnaire.chercherClient(idC);
                    if (clientExist != null) {
                        System.out.print("Numéro du nouveau compte : ");
                        String numC = scanner.nextLine();
                        System.out.print("Solde initial : ");
                        double soldeInit = scanner.nextDouble();
                        
                        // Utilisation directe des deux classes
                        CompteBancaire nouveauCompte = new CompteBancaire(numC, soldeInit);
                        clientExist.ajouterCompte(nouveauCompte);
                    } else {
                        System.out.println("Erreur : Client introuvable.");
                    }
                    break;

                case 3:
                    System.out.print("ID du client : ");
                    Client cDepot = gestionnaire.chercherClient(scanner.nextLine());
                    if (cDepot != null) {
                        System.out.print("Numéro de compte : ");
                        CompteBancaire cb = cDepot.chercherCompte(scanner.nextLine());
                        if (cb != null) {
                            System.out.print("Montant à déposer : ");
                            cb.deposer(scanner.nextDouble());
                        } else {
                            System.out.println("Erreur : Compte introuvable.");
                        }
                    } else {
                        System.out.println("Erreur : Client introuvable.");
                    }
                    break;

                case 4:
                    System.out.print("ID du client : ");
                    Client cRetrait = gestionnaire.chercherClient(scanner.nextLine());
                    if (cRetrait != null) {
                        System.out.print("Numéro de compte : ");
                        CompteBancaire cb = cRetrait.chercherCompte(scanner.nextLine());
                        if (cb != null) {
                            System.out.print("Montant à retirer : ");
                            cb.retirer(scanner.nextDouble());
                        } else {
                            System.out.println("Erreur : Compte introuvable.");
                        }
                    } else {
                        System.out.println("Erreur : Client introuvable me.");
                    }
                    break;

                case 5:
                    System.out.print("ID du client : ");
                    Client cAffich = gestionnaire.chercherClient(scanner.nextLine());
                    if (cAffich != null) {
                        cAffich.afficherDetails();
                    } else {
                        System.out.println("Erreur : Client introuvable.");
                    }
                    break;

                case 6:
                    System.out.println("Fermeture du gestionnaire.");
                    break;

                default:
                    System.out.println("Option invalide.");
            }
        } while (choix != 6);

        scanner.close();
    }
}