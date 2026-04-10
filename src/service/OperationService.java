package service;

import dao.CompteDAO;
import dao.OperationDAO;
import model.Compte;
import model.Operation;
import java.util.List;

public class OperationService {
    private OperationDAO operationDAO = new OperationDAO();
    private CompteDAO compteDAO = new CompteDAO();

    public boolean depot(String numeroCompte, double montant) {
        Compte c = compteDAO.trouverParNumero(numeroCompte);
        if (c == null) { System.out.println("Compte introuvable."); return false; }

        compteDAO.mettreAJourSolde(numeroCompte, c.getSolde() + montant);

        Operation op = new Operation();
        op.setTypeOperation("DEPOT");
        op.setMontant(montant);
        op.setCompteSource(numeroCompte);
        op.setCompteDestination("-");
        op.setMarchand("-");
        return operationDAO.enregistrer(op);
    }

    public boolean retrait(String numeroCompte, double montant) {
        Compte c = compteDAO.trouverParNumero(numeroCompte);
        if (c == null) { System.out.println("Compte introuvable."); return false; }
        if (c.getSolde() < montant) { System.out.println("Solde insuffisant."); return false; }

        compteDAO.mettreAJourSolde(numeroCompte, c.getSolde() - montant);

        Operation op = new Operation();
        op.setTypeOperation("RETRAIT");
        op.setMontant(montant);
        op.setCompteSource(numeroCompte);
        op.setCompteDestination("-");
        op.setMarchand("-");
        return operationDAO.enregistrer(op);
    }

    public boolean transfert(String source, String destination, double montant) {
    Compte src = compteDAO.trouverParNumero(source);
    Compte dest = compteDAO.trouverParNumero(destination);
    if (src == null || dest == null) { System.out.println("Compte introuvable."); return false; }
    if (src.getSolde() < montant) { System.out.println("Solde insuffisant."); return false; }

    // Frais = 1% du montant, minimum 5 FCFA
    double frais = Math.max(5.0, montant * 0.01);
    double totalDebit = montant + frais;

    if (src.getSolde() < totalDebit) {
        System.out.println("Solde insuffisant (montant + frais de " + frais + " FCFA = " + totalDebit + " FCFA).");
        return false;
    }

    compteDAO.mettreAJourSolde(source, src.getSolde() - totalDebit);
    compteDAO.mettreAJourSolde(destination, dest.getSolde() + montant);

    Operation opSource = new Operation();
    opSource.setTypeOperation("TRANSFERT");
    opSource.setMontant(montant);
    opSource.setFrais(frais);
    opSource.setCompteSource(source);
    opSource.setCompteDestination(destination);
    opSource.setMarchand("-");
    return operationDAO.enregistrer(opSource);
}

    public boolean paiementMarchand(String numeroCompte, String nomMarchand, double montant) {
        Compte c = compteDAO.trouverParNumero(numeroCompte);
        if (c == null) { System.out.println("Compte introuvable."); return false; }
        if (c.getSolde() < montant) { System.out.println("Solde insuffisant."); return false; }

        // Frais = 1% du montant, minimum 5 FCFA — payés par le marchand (déduits de ce qu'il reçoit)
        double frais = Math.max(5.0, montant * 0.01);
        double montantMarchand = montant - frais;

        // Le client est débité du montant total
        compteDAO.mettreAJourSolde(numeroCompte, c.getSolde() - montant);

        // Le marchand reçoit montant - frais
        dao.MarchandDAO marchandDAO = new dao.MarchandDAO();
        model.Marchand marchand = marchandDAO.rechercherParNom(nomMarchand);
        Compte compteMarchand = null;
        if (marchand != null) {
            compteMarchand = compteDAO.trouverParMarchandId(marchand.getId());
            if (compteMarchand != null) {
                compteDAO.mettreAJourSolde(compteMarchand.getNumeroCompte(),
                        compteMarchand.getSolde() + montantMarchand);
            }
        }

        // Opération côté client
        Operation opClient = new Operation();
        opClient.setTypeOperation("PAIEMENT");
        opClient.setMontant(montant);
        opClient.setFrais(frais);
        opClient.setCompteSource(numeroCompte);
        opClient.setCompteDestination(compteMarchand != null ? compteMarchand.getNumeroCompte() : "-");
        opClient.setMarchand(nomMarchand);
        operationDAO.enregistrer(opClient);

        // Opération côté marchand (réception)
        if (compteMarchand != null) {
            Operation opMarchand = new Operation();
            opMarchand.setTypeOperation("PAIEMENT_RECU");
            opMarchand.setMontant(montantMarchand);
            opMarchand.setFrais(frais);
            opMarchand.setCompteSource(numeroCompte);
            opMarchand.setCompteDestination(compteMarchand.getNumeroCompte());
            opMarchand.setMarchand(nomMarchand);
            operationDAO.enregistrer(opMarchand);
        }
        return true;
    }

    public List<Operation> toutesLesOperations() {
        return operationDAO.getToutesLesOperations();
    }

    public List<Operation> operationsParDate(String date) {
    return operationDAO.getOperationsParDate(date);
}

    public List<Operation> operationsParCompte(String numero) {
        return operationDAO.getOperationsParCompte(numero);
    }

    public List<Operation> operationsParCompteEtDate(String numero, String date) {
        return operationDAO.getOperationsParCompteEtDate(numero, date);
    }
}
