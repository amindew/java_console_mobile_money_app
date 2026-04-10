package ui;

import model.Client;
import model.Compte;
import model.Marchand;
import model.Operation;
import service.ClientService;
import service.CompteService;
import service.MarchandService;
import service.OperationService;
import util.Utils;

import java.util.List;
import java.util.Scanner;

public class MenuAdmin {
    private Scanner sc = new Scanner(System.in);
    private ClientService clientService     = new ClientService();
    private CompteService compteService     = new CompteService();
    private OperationService operationService = new OperationService();
    private MarchandService marchandService = new MarchandService();

    public void afficher() {
        int choix = 0;
        while (choix != 7) {
            System.out.println("\n");
            System.out.println("|--------------------------|");
            System.out.println("|      MENU ADMIN          |");
            System.out.println("|--------------------------|");
            System.out.println("1 - Gestion des clients");
            System.out.println("2 - Gestion des comptes");
            System.out.println("3 - Gestion des marchands");
            System.out.println("4 - Liste de toutes les opérations");
            System.out.println("5 - Recherche d'opérations par date");
            System.out.println("6 - Statistiques");
            System.out.println("7 - Quitter");
            System.out.print("\nVotre choix : ");
            choix = Utils.lireEntier(sc);

            switch (choix) {
                case 1: menuClients(); break;
                case 2: menuComptes(); break;
                case 3: menuMarchands(); break;
                case 4: toutesOperations(); break;
                case 5: operationsParDate(); break;
                case 6: statistiques(); break;
                case 7: System.out.println("Au revoir !"); break;
                default: System.out.println("Choix invalide.");
            }
        }
    }

    //SOUS-MENU CLIENTS 
   private void menuClients() {
    System.out.println("\n--- Gestion des clients ---");
    System.out.println("1 - Afficher tous les clients");
    System.out.println("2 - Rechercher un client par téléphone");
    System.out.print("Votre choix : ");
    int c = Utils.lireEntier(sc);

    switch (c) {
        case 1:
            List<Client> tous = clientService.afficherClients();
            System.out.println("\n--- " + tous.size() + " client(s) ---");
            for (Client cl : tous) System.out.println(cl);
            break;
        case 2:
            System.out.print("Téléphone : "); String tel = sc.nextLine();
            Client client = clientService.rechercherClient(tel);
            if (client != null) {
                System.out.println(" " + client);
                Compte cp = compteService.getCompteParClient(client.getId());
                if (cp != null) System.out.println("   └─ " + cp);
                else System.out.println("   └─ Aucun compte.");
            } else System.out.println(" Client introuvable.");
            break;
    }
}

    //SOUS-MENU COMPTES 
    private void menuComptes() {
    System.out.println("\n--- Gestion des comptes ---");
    System.out.println("1 - Voir tous les comptes clients");
    System.out.println("2 - Voir tous les comptes marchands");
    System.out.println("3 - Voir tous les comptes (clients + marchands)");
    System.out.println("4 - Rechercher un compte client (par téléphone)");
    System.out.println("5 - Rechercher un compte marchand (par nom)");
    System.out.print("Votre choix : ");
    int c = Utils.lireEntier(sc);

    switch (c) {
        case 1:
            // Tous les comptes clients
            List<Compte> comptesClients = compteService.tousLesComptesClients();
            if (comptesClients.isEmpty()) { System.out.println("Aucun compte client."); break; }
            System.out.println("\n--- Comptes Clients ---");
            for (Compte cp : comptesClients) {
                Client cl = clientService.rechercherParId(cp.getClientId());
                System.out.println("  • " + cp.getNumeroCompte() 
                    + " | " + (cl != null ? cl.getPrenom() + " " + cl.getNom() : "Inconnu")
                    + " | Solde : " + cp.getSolde() + " FCFA");
            }
            break;

        case 2:
            // Tous les comptes marchands
            List<Compte> comptesMarchands = compteService.tousLesComptesMarchands();
            if (comptesMarchands.isEmpty()) { System.out.println("Aucun compte marchand."); break; }
            System.out.println("\n--- Comptes Marchands ---");
            for (Compte cp : comptesMarchands) {
                Marchand m = marchandService.rechercherParId(cp.getMarchandId());
                System.out.println("  • " + cp.getNumeroCompte() 
                    + " | " + (m != null ? m.getNom() : "Inconnu")
                    + " | Solde : " + cp.getSolde() + " FCFA");
            }
            break;

        case 3:
            // Tous les comptes (clients + marchands)
            List<Compte> tousComptes = compteService.tousLesComptes();
            if (tousComptes.isEmpty()) { System.out.println("Aucun compte."); break; }
            System.out.println("\n--- Tous les comptes ---");
            for (Compte cp : tousComptes) {
                String proprietaire;
                if (cp.getClientId() != 0) {
                    Client cl = clientService.rechercherParId(cp.getClientId());
                    proprietaire = "CLIENT - " + (cl != null ? cl.getPrenom() + " " + cl.getNom() : "Inconnu");
                } else {
                    Marchand m = marchandService.rechercherParId(cp.getMarchandId());
                    proprietaire = "MARCHAND - " + (m != null ? m.getNom() : "Inconnu");
                }
                System.out.println("  • " + cp.getNumeroCompte() 
                    + " | " + proprietaire 
                    + " | Solde : " + cp.getSolde() + " FCFA");
            }
            break;
 
        case 4:
            // Compte client par téléphone
            System.out.print("Téléphone du client : ");
            String tel = sc.nextLine();
            Client cl = clientService.rechercherClient(tel);
            if (cl == null) { System.out.println("Client introuvable."); break; }
            Compte cpClient = compteService.getCompteParClient(cl.getId());
            if (cpClient != null)
                System.out.println(cl.getPrenom() + " " + cl.getNom() 
                    + " → " + cpClient.getNumeroCompte() 
                    + " | Solde : " + cpClient.getSolde() + " FCFA");
            else System.out.println("Ce client n'a pas de compte.");
            break;

        case 5:
            // Compte marchand par nom
            System.out.print("Nom du marchand : ");
            String nom = sc.nextLine();
            Marchand m = marchandService.rechercherParNom(nom);
            if (m == null) { System.out.println("Marchand introuvable."); break; }
            Compte cpMarchand = compteService.getCompteParMarchand(m.getId());
            if (cpMarchand != null)
                System.out.println(m.getNom() + " (" + m.getAdresse() + ")"
                    + " → " + cpMarchand.getNumeroCompte() 
                    + " | Solde : " + cpMarchand.getSolde() + " FCFA");
            else System.out.println("Ce marchand n'a pas de compte.");
            break;

        default:
            System.out.println("Choix invalide.");
    }
}

    //SOUS-MENU MARCHANDS
    private void menuMarchands() {
        System.out.println("\n--- Gestion des marchands ---");
        System.out.println("1 - Afficher tous les marchands");
        System.out.print("Votre choix : ");
        int c = Utils.lireEntier(sc);

        switch (c) {
            case 1:
                List<Marchand> marchands = marchandService.tousLesMarchands();
                if (marchands.isEmpty()) { System.out.println("Aucun marchand enregistré."); break; }
                for (Marchand m : marchands) System.out.println(m);
                break;
        }
    }

    //  OPÉRATIONS 
    private void toutesOperations() {
        List<Operation> liste = operationService.toutesLesOperations();
        if (liste.isEmpty()) { System.out.println("Aucune opération."); return; }
        System.out.println("\n--- Toutes les opérations (" + liste.size() + ") ---");
        for (Operation op : liste) System.out.println(op);
    }

    private void operationsParDate() {
        System.out.print("Date (format YYYY-MM-DD) : "); String date = sc.nextLine();
        List<Operation> liste = operationService.operationsParDate(date);
        if (liste.isEmpty()) { System.out.println("Aucune opération à cette date."); return; }
        System.out.println("\n--- Opérations du " + date + " ---");
        for (Operation op : liste) System.out.println(op);
    }

    private void statistiques() {
    System.out.println("\n--- Statistiques ---");
    System.out.println("Nombre d'utilisateurs    : " + (clientService.afficherClients().size()  + marchandService.tousLesMarchands().size()));
    System.out.println("Nombre de clients    : " + clientService.afficherClients().size());
    System.out.println("Nombre de marchands  : " + marchandService.tousLesMarchands().size());
    
    List<Operation> ops = operationService.toutesLesOperations();
    System.out.println("Nombre d'opérations  : " + ops.size());
    
    double total = ops.stream().mapToDouble(Operation::getMontant).sum();
    double totalDepots = ops.stream()
        .filter(o -> o.getTypeOperation().equals("DEPOT"))
        .mapToDouble(Operation::getMontant).sum();
    double totalRetraits = ops.stream()
        .filter(o -> o.getTypeOperation().equals("RETRAIT"))
        .mapToDouble(Operation::getMontant).sum();
    double totalTransferts = ops.stream()
        .filter(o -> o.getTypeOperation().equals("TRANSFERT"))
        .mapToDouble(Operation::getMontant).sum();
    double totalPaiements = ops.stream()
        .filter(o -> o.getTypeOperation().equals("PAIEMENT"))
        .mapToDouble(Operation::getMontant).sum();

    double totalFrais = ops.stream().mapToDouble(Operation::getFrais).sum();

    System.out.println("Volume total traité  : " + total      + " FCFA");
    System.out.println("  dont Dépôts        : " + totalDepots    + " FCFA");
    System.out.println("  dont Retraits      : " + totalRetraits  + " FCFA");
    System.out.println("  dont Transferts    : " + totalTransferts+ " FCFA");
    System.out.println("  dont Paiements marchands   : " + totalPaiements + " FCFA");
    System.out.println("Total frais collectés: " + totalFrais + " FCFA");
}
}