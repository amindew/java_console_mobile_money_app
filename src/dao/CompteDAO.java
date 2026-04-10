package dao;

import database.DatabaseConnection;
import model.Compte;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class CompteDAO {

    // traducteur entre la base de données et Java (ResultSet -> Compte)
    private Compte mapper(ResultSet rs) throws SQLException {
        Compte c = new Compte();
        c.setId(rs.getInt("id"));
        c.setNumeroCompte(rs.getString("numero_compte"));
        c.setSolde(rs.getDouble("solde"));
        c.setClientId(rs.getInt("client_id"));
        c.setMarchandId(rs.getInt("marchand_id"));
        return c;
    }

    // Créer un compte client
    public boolean creer(Compte c) {
    String sql;
    if (c.getClientId() != 0) {
        sql = "INSERT INTO COMPTE (numero_compte, solde, client_id) VALUES (?,?,?)";
    } else {
        sql = "INSERT INTO COMPTE (numero_compte, solde) VALUES (?,?)";
    }
    try (Connection con = DatabaseConnection.getConnection();
         PreparedStatement ps = con.prepareStatement(sql)) {
        ps.setString(1, c.getNumeroCompte());
        ps.setDouble(2, c.getSolde());
        if (c.getClientId() != 0) ps.setInt(3, c.getClientId());
        ps.executeUpdate();
        return true;
    } catch (Exception e) {
        System.out.println("Erreur lors de la création du compte : " + e.getMessage());
        return false;
    }
}

    // Créer un compte marchand
    public boolean creerCompteMarchand(String numeroCompte, int marchandId) {
        String sql = "INSERT INTO COMPTE (numero_compte, solde, marchand_id) VALUES (?,0,?)";
        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, numeroCompte);
            ps.setInt(2, marchandId);
            ps.executeUpdate();
            return true;
        } catch (Exception e) {
            System.out.println("Erreur lors de la création du compte marchand : " + e.getMessage());
            return false;
        }
    }

    public Compte trouverParNumero(String numero) {
        String sql = "SELECT * FROM COMPTE WHERE numero_compte = ?";
        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, numero);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) return mapper(rs);
        } catch (Exception e) {
            System.out.println("Erreur lors de la recherche du compte : " + e.getMessage());
        }
        return null;
    }

    public Compte trouverParClientId(int clientId) {
        String sql = "SELECT * FROM COMPTE WHERE client_id = ?";
        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, clientId);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) return mapper(rs);
        } catch (Exception e) {
            System.out.println("Erreur : " + e.getMessage());
        }
        return null;
    }

    //  Trouver le compte d'un marchand
    public Compte trouverParMarchandId(int marchandId) {
        String sql = "SELECT * FROM COMPTE WHERE marchand_id = ?";
        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, marchandId);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) return mapper(rs);
        } catch (Exception e) {
            System.out.println("Erreur lors de la recherche du compte marchand : " + e.getMessage());
        }
        return null;
    }

    //  Tous les comptes clients uniquement
    public List<Compte> tousLesComptesClients() {
        List<Compte> liste = new ArrayList<>();
        String sql = "SELECT * FROM COMPTE WHERE client_id IS NOT NULL AND client_id != 0";
        try (Connection con = DatabaseConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) liste.add(mapper(rs));
        } catch (Exception e) {
            System.out.println("Erreur lors de l'affichage des comptes clients : " + e.getMessage());
        }
        return liste;
    }

    //  Tous les comptes marchands uniquement
    public List<Compte> tousLesComptesMarchands() {
        List<Compte> liste = new ArrayList<>();
        String sql = "SELECT * FROM COMPTE WHERE marchand_id IS NOT NULL AND marchand_id != 0";
        try (Connection con = DatabaseConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) liste.add(mapper(rs));
        } catch (Exception e) {
            System.out.println("Erreur lors de l'affichage des comptes marchands : " + e.getMessage());
        }
        return liste;
    }

    //  Tous les comptes (clients + marchands)
    public List<Compte> getTousLesComptes() {
        List<Compte> liste = new ArrayList<>();
        String sql = "SELECT * FROM COMPTE";
        try (Connection con = DatabaseConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) liste.add(mapper(rs));
        } catch (Exception e) {
            System.out.println("Erreur lors de l'affichage des comptes : " + e.getMessage());
        }
        return liste;
    }

    public boolean mettreAJourSolde(String numero, double nouveauSolde) {
        String sql = "UPDATE COMPTE SET solde = ? WHERE numero_compte = ?";
        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setDouble(1, nouveauSolde);
            ps.setString(2, numero);
            ps.executeUpdate();
            return true;
        } catch (Exception e) {
            System.out.println("Erreur lors de la mise à jour du solde : " + e.getMessage());
            return false;
        }
    }
}