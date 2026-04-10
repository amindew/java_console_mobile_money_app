package ui;

import model.Compte;
import model.Marchand;
import model.Operation;
import service.CompteService;
import service.MarchandService;
import service.OperationService;
import util.Utils;

import java.util.List;
import java.util.Scanner;

public class MenuMarchand {
    private Scanner sc = new Scanner(System.in);
    private CompteService compteService       = new CompteService();
    private OperationService operationService = new OperationService();
    private MarchandService marchandService   = new MarchandService();
    private Marchand marchandConnecte;

    public MenuMarchand(Marchand marchand) {
        this.marchandConnecte = marchand;
    }

    public void afficher() {
        // Chercher le compte via marchand_id
        Compte monCompte = compteService.getCompteParMarchand(marchandConnecte.getId());
        if (monCompte == null) {
    compteService.creerCompteMarchand(marchandConnecte.getId(), marchandConnecte.getTelephone());
    monCompte = compteService.getCompteParMarchand(marchandConnecte.getId());
}

        int choix = -1;
        while (choix != 0) {
            monCompte = compteService.consulterCompte(monCompte.getNumeroCompte());

            System.err.println("\n");
            System.out.println("|------------------------------|");
            System.out.println("|       ESPACE MARCHAND        |");
            System.out.println("|------------------------------|");
            System.out.println("\nBienvenue " + marchandConnecte.getNom()
                +" |Numéro de compte  : " + monCompte.getNumeroCompte() + " | SOLDE : " + monCompte.getSolde() + " FCFA\n");
            System.out.println("1 - Retrait");
            System.out.println("2 - Mes opérations");
            System.out.println("0 - Déconnexion");
            System.out.print("\nVotre choix : ");
            choix = Utils.lireEntier(sc);

            switch (choix) {
                case 1: retrait(monCompte); break;
                case 2: mesOperations(monCompte); break;
                case 0: System.out.println("Déconnexion..."); break;
                default: System.out.println("Choix invalide.");
            }
        }
    }

    private void retrait(Compte c) {
        System.out.print("Montant à retirer (0 pour annuler) : ");
        double montant = Utils.lireDouble(sc);
        if (montant == 0) { System.out.println("Opération annulée."); return; }
        if (montant < 500) { System.out.println("Montant invalide (minimum 500 FCFA)."); return; }
        if (operationService.retrait(c.getNumeroCompte(), montant))
            System.out.println("Retrait de " + montant + " FCFA reussi !");
    }

    private void mesOperations(Compte c) {
        List<Operation> liste = operationService.operationsParCompte(c.getNumeroCompte());
        if (liste.isEmpty()) { System.out.println("Aucune operation."); return; }
        System.out.println("\n--- Mes operations ---");
        for (Operation op : liste) {
            String ligne;
            if (op.getTypeOperation().equals("PAIEMENT_RECU")) {
                double montantEnvoye = op.getMontant() + op.getFrais();
                ligne = "[" + op.getDateOperation() + "] PAIEMENT_RECU"
                    + " | De: " + op.getCompteSource()
                    + " | Envoyé: " + montantEnvoye + " FCFA"
                    + " | Frais marchand: " + op.getFrais() + " FCFA"
                    + " | Reçu: " + op.getMontant() + " FCFA";
            } else {
                ligne = "[" + op.getDateOperation() + "] "
                    + op.getTypeOperation() + " | " + op.getMontant() + " FCFA";
                if (op.getFrais() > 0) ligne += " | Frais: " + op.getFrais() + " FCFA";
                if (op.getTypeOperation().equals("RETRAIT"))
                    ligne += " | Compte: " + op.getCompteSource();
            }
            System.out.println(ligne);
        }
    }
}
