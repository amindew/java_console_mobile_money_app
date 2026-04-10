package service;

import dao.MarchandDAO;
import model.Marchand;
import java.util.List;

public class MarchandService {
    private MarchandDAO marchandDAO = new MarchandDAO();

    // Inscription et création automatique du compte marchand 
    public boolean inscrire(String nom, String telephone, String adresse, String motDePasse) {
        return marchandDAO.ajouter(new Marchand(nom, telephone, adresse, motDePasse));
    }

    // Connexion : vérification du nom et du mot de passe
    public Marchand connecter(String nom, String motDePasse) {
        Marchand m = marchandDAO.rechercherParNom(nom);
        if (m != null && m.getMotDePasse().equals(motDePasse)) return m;
        return null;
    }

    public List<Marchand> tousLesMarchands() {
        return marchandDAO.getTousLesMarchands();
    }

    public Marchand rechercherParNom(String nom) {
        return marchandDAO.rechercherParNom(nom);
    }

    public Marchand rechercherParId(int id) {
    return marchandDAO.rechercherParId(id);
}
}