package service;

import java.util.List;

import dao.CompteDAO;
import model.Compte;

public class CompteService {
    private CompteDAO compteDAO = new CompteDAO();

    public boolean creerCompte(int clientId) {
        //  numéro de compte unique
        String numero = "MM" + System.currentTimeMillis();
        Compte c = new Compte(numero, 0, clientId);
        return compteDAO.creer(c);
    }

    public Compte consulterCompte(String numero) {
        return compteDAO.trouverParNumero(numero);
    }

    public Compte getCompteParClient(int clientId) {
        return compteDAO.trouverParClientId(clientId);
    }

    public boolean mettreAJourSolde(String numero, double nouveauSolde) {
        return compteDAO.mettreAJourSolde(numero, nouveauSolde);
    }

public boolean creerCompteMarchand(int marchandId, String telephone) {
    return compteDAO.creerCompteMarchand(telephone, marchandId);
}

public List<Compte> tousLesComptesClients() {
    return compteDAO.tousLesComptesClients();
}

public List<Compte> tousLesComptesMarchands() {
    return compteDAO.tousLesComptesMarchands();
}

public List<Compte> tousLesComptes() {
    return compteDAO.getTousLesComptes();
}

public Compte getCompteParMarchand(int marchandId) {
    return compteDAO.trouverParMarchandId(marchandId);
}

}
