package dao;

import database.DatabaseConnection;
import model.Client;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
 
public class ClientDAO {

    // Ajouter un client
    public boolean ajouter(Client c) {
        String sql = "INSERT INTO CLIENT (nom, prenom, telephone, adresse, mot_de_passe) VALUES (?,?,?,?,?)";
        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, c.getNom());
            ps.setString(2, c.getPrenom());
            ps.setString(3, c.getTelephone());
            ps.setString(4, c.getAdresse());
            ps.setString(5, c.getMotDePasse());
            ps.executeUpdate();
            return true;
        } catch (Exception e) {
            System.out.println("Erreur lors de l'ajout du client : " + e.getMessage());
            return false;
        }
    }

    // Afficher tous les clients
    public List<Client> getTousLesClients() {
        List<Client> liste = new ArrayList<>();
        String sql = "SELECT * FROM CLIENT";
        try (Connection con = DatabaseConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                Client c = new Client();
                c.setId(rs.getInt("id"));
                c.setNom(rs.getString("nom"));
                c.setPrenom(rs.getString("prenom"));
                c.setTelephone(rs.getString("telephone"));
                c.setAdresse(rs.getString("adresse"));
                liste.add(c);
            }
        } catch (Exception e) {
            System.out.println("Erreur lors de l'affichage de la liste  : " + e.getMessage());
        }
        return liste;
    }

    // Rechercher par id
    public Client rechercherParId(int id) {
    String sql = "SELECT * FROM CLIENT WHERE id = ?";
    try (Connection con = DatabaseConnection.getConnection();
         PreparedStatement ps = con.prepareStatement(sql)) {
        ps.setInt(1, id);
        ResultSet rs = ps.executeQuery();
        if (rs.next()) { 
            Client c = new Client();
            c.setId(rs.getInt("id"));
            c.setNom(rs.getString("nom"));
            c.setPrenom(rs.getString("prenom"));
            c.setTelephone(rs.getString("telephone"));
            c.setAdresse(rs.getString("adresse"));
            return c;
        }
    } catch (Exception e) {
        System.out.println("Erreur recherche par id : " + e.getMessage());
    }
    return null;
}

    // Rechercher par téléphone
    public Client rechercherParTelephone(String telephone) {
        String sql = "SELECT * FROM CLIENT WHERE telephone = ?";
        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, telephone);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                Client c = new Client();
                c.setId(rs.getInt("id"));
                c.setNom(rs.getString("nom"));
                c.setPrenom(rs.getString("prenom"));
                c.setTelephone(rs.getString("telephone"));
                c.setAdresse(rs.getString("adresse"));
                c.setMotDePasse(rs.getString("mot_de_passe"));
                return c;
            }
        } catch (Exception e) {
            System.out.println("Erreur lors de la recherche du client : " + e.getMessage());
        } 
        return null;
    }
}
