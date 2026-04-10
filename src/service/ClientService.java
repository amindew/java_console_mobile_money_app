package service;

import dao.ClientDAO;
import model.Client;
import java.util.List;

public class ClientService {
    private ClientDAO clientDAO = new ClientDAO();

    // Supprime tous les espaces d'un numéro de téléphone
    private String normaliserTelephone(String telephone) { 
        if (telephone == null) return "";
        return telephone.replaceAll("\\s+", "");
    }

    public boolean ajouterClient(String nom, String prenom, String tel, String adresse, String mdp) {
        // On stocke toujours le numéro sans espaces en base
        Client c = new Client(nom, prenom, normaliserTelephone(tel), adresse, mdp);
        return clientDAO.ajouter(c);
    }

    public List<Client> afficherClients() {
        return clientDAO.getTousLesClients();
    }

    public Client rechercherClient(String telephone) {
        // On recherche toujours sans espaces, quel que soit le format saisi
        return clientDAO.rechercherParTelephone(normaliserTelephone(telephone));
    }

    public Client connecter(String telephone, String motDePasse) {
        Client c = clientDAO.rechercherParTelephone(normaliserTelephone(telephone));
        if (c != null && c.getMotDePasse().equals(motDePasse)) return c;
        return null;
    }

    // Validation numéro senegalais format: 70, 75, 76, 77, 78 suivi de 7 chiffres
    public boolean estNumeroValide(String telephone) {
        // Supprimer les espaces pour normaliser
        String numero = telephone.replaceAll("\\s+", "");
        // Format : 70, 75, 76, 77, 78 suivi de 7 chiffres
        return numero.matches("^(70|75|76|77|78)\\d{7}$");
    }

    public Client rechercherParId(int id) {
    return clientDAO.rechercherParId(id);
}
}