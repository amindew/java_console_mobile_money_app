package ui;

import model.Compte;
import model.Marchand;
import model.Operation;
import service.CompteService;
import service.MarchandService;
import service.OperationService;
import model.Client;
import util.Utils;

import java.util.List;
import java.util.Scanner;

public class MenuClient {
    private Scanner sc = new Scanner(System.in);
    private CompteService compteService       = new CompteService();
    private OperationService operationService = new OperationService();
    private MarchandService marchandService   = new MarchandService();
    private Client clientConnecte;

    public MenuClient(Client client) {
        this.clientConnecte = client;
    }

    public void afficher() {
        Compte monCompte = compteService.getCompteParClient(clientConnecte.getId());

        int choix = -1;
        while (choix != 0) {
            monCompte = compteService.consulterCompte(monCompte.getNumeroCompte());

            System.out.println("\n");
            System.out.println("|--------------------------------|");
            System.out.println("|        MON ESPACE CLIENT       |");
            System.out.println("|--------------------------------|");
            System.out.println("\n Bonjour " + clientConnecte.getPrenom()
                +"! votre numéro de compte est le suivant : " + monCompte.getNumeroCompte() + " | SOLDE : " + monCompte.getSolde() + " FCFA\n");
            System.out.println("1 - Depot");
            System.out.println("2 - Retrait");
            System.out.println("3 - Transfert");
            System.out.println("4 - Paiement marchand");
            System.out.println("5 - Mes operations");
            System.out.println("6 - Mes operations par date");
            System.out.println("0 - Deconnexion");
            System.out.print("\nVotre choix : ");
            choix = Utils.lireEntier(sc);

            switch (choix) {
                case 1: depot(monCompte); ; break;
                case 2: retrait(monCompte); ; break;
                case 3: transfert(monCompte); ; break;
                case 4: paiement(monCompte); ; break;
                case 5: mesOperations(monCompte); ; break;
                case 6: mesOperationsParDate(monCompte); ; break;
                case 0: System.out.println("Deconnexion..."); break;
                default: System.out.println("Choix invalide.");
            }
        }
    }

    private void depot(Compte c) {
        System.out.print("Montant à déposer (tapez 0 pour annuler) : ");
        double montant = Utils.lireDouble(sc);
        if (montant == 0) { System.out.println("Opération annulée."); return; }
        if (montant < 5) { System.out.println("Montant invalide (minimum 5 FCFA)."); return; }
        if (operationService.depot(c.getNumeroCompte(), montant))
            System.out.println("Dépôt de " + montant + " FCFA reussi !");
    }

    private void retrait(Compte c) {
        System.out.print("Montant à retirer (0 pour annuler) : ");
        double montant = Utils.lireDouble(sc);
        if (montant == 0) { System.out.println("Opération annulée."); return; }
        if (montant < 500) { System.out.println("Montant invalide (minimum 500 FCFA)."); return; }
        if (operationService.retrait(c.getNumeroCompte(), montant))
            System.out.println("Retrait de " + montant + " FCFA reussi !");
    }

    private void transfert(Compte c) {
        System.out.print("Numéro de téléphone du destinataire (0 pour annuler) : ");
        String telephone = sc.nextLine();
        if (telephone.equals("0")) { System.out.println("Opération annulée."); return; }

        service.ClientService clientService = new service.ClientService();
        model.Client destinataire = clientService.rechercherClient(telephone);
        if (destinataire == null) { System.out.println("Aucun client trouvé avec ce numéro."); return; }

        Compte compteDestinataire = compteService.getCompteParClient(destinataire.getId());
        if (compteDestinataire == null) { System.out.println("Ce client n'a pas encore de compte."); return; }

        System.out.println("Destinataire : " + destinataire.getPrenom() + " " + destinataire.getNom());
        System.out.print("Montant (0 pour annuler) : ");
        double montant = Utils.lireDouble(sc);
        if (montant == 0) { System.out.println("Opération annulée."); return; }
        if (montant < 5) { System.out.println("Montant invalide (minimum 5 FCFA)."); return; }

        double frais = Math.max(5.0, montant * 0.01);
        double totalDebit = montant + frais;
        System.out.println("\n--- Recapitulatif du transfert ---");
        System.out.println("  Destinataire      : " + destinataire.getPrenom() + " " + destinataire.getNom());
        System.out.println("  Montant envoye    : " + montant + " FCFA");
        System.out.println("  Frais (1%, min 5) : " + frais + " FCFA");
        System.out.println("  Total debite      : " + totalDebit + " FCFA");
        System.out.println("  Montant recu      : " + montant + " FCFA");
        System.out.print("\nConfirmer ? (O/N) : ");
        String confirm = sc.nextLine().trim().toUpperCase();
        if (!confirm.equals("O")) { System.out.println("Transfert annule."); return; }

        if (operationService.transfert(c.getNumeroCompte(), compteDestinataire.getNumeroCompte(), montant))
            System.out.println("Transfert de " + montant + " FCFA vers " + destinataire.getPrenom() + " reussi !");
    }

    private void paiement(Compte c) {
        List<Marchand> marchands = marchandService.tousLesMarchands();
        if (marchands.isEmpty()) { System.out.println("Aucun marchand disponible."); return; }
        System.out.println("\n--- Marchands disponibles ---");
        for (Marchand m : marchands) System.out.println("  * " + m.getNom() + " (" + m.getAdresse() + ")");

        System.out.print("\nNom du marchand (0 pour annuler) : ");
        String nomMarchand = sc.nextLine();
        if (nomMarchand.equals("0")) { System.out.println("Operation annulée."); return; }

        Marchand marchand = marchandService.rechercherParNom(nomMarchand);
        if (marchand == null) { System.out.println("Marchand introuvable."); return; }

        System.out.print("Montant (0 pour annuler) : ");
        double montant = Utils.lireDouble(sc);
        if (montant == 0) { System.out.println("Operation annulee."); return; }
        if (montant < 5) { System.out.println("Montant invalide (minimum 5 FCFA)."); return; }

        double frais = Math.max(5.0, montant * 0.01);
        double montantMarchand = montant - frais;
        System.out.println("\n--- Recapitulatif du paiement ---");
        System.out.println("  Marchand          : " + marchand.getNom() + " (" + marchand.getAdresse() + ")");
        System.out.println("  Montant payé      : " + montant + " FCFA");
        System.out.println("  Frais (1%, min 5) : " + frais + " FCFA");
        System.out.println("  Total débité      : " + montant + " FCFA");
        System.out.println("  Reçu par marchand : " + montantMarchand + " FCFA");
        System.out.print("\nConfirmer ? (O/N) : ");
        String confirm = sc.nextLine().trim().toUpperCase();
        if (!confirm.equals("O")) { System.out.println("Paiement annulé."); return; }

        if (operationService.paiementMarchand(c.getNumeroCompte(), marchand.getNom(), montant))
            System.out.println("Paiement de " + montant + " FCFA a " + marchand.getNom() + " réussi !");
    }

    private void mesOperations(Compte c) {
        List<Operation> liste = operationService.operationsParCompte(c.getNumeroCompte());
        if (liste.isEmpty()) { System.out.println("Aucune opération."); return; }
        System.out.println("\n--- Mes opérations ---");
        for (Operation op : liste) System.out.println(op);
    }

    private void mesOperationsParDate(Compte c) {
        System.out.print("Date (format YYYY-MM-DD) : ");
        String date = sc.nextLine().trim();
        List<Operation> liste = operationService.operationsParCompteEtDate(c.getNumeroCompte(), date);
        if (liste.isEmpty()) { System.out.println("Aucune opération à cette date."); return; }
        System.out.println("\n--- Mes opérations du " + date + " ---");
        for (Operation op : liste) System.out.println(op);
    }
}
