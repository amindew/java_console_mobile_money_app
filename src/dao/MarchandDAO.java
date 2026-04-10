package dao;

import database.DatabaseConnection;
import model.Marchand;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class MarchandDAO {

   public boolean ajouter(Marchand m) {
    String sql = "INSERT INTO MARCHAND (nom, telephone, adresse, mot_de_passe) VALUES (?,?,?,?)";
    try (Connection con = DatabaseConnection.getConnection();
         PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
        ps.setString(1, m.getNom());
        ps.setString(2, m.getTelephone());
        ps.setString(3, m.getAdresse());
        ps.setString(4, m.getMotDePasse());
        ps.executeUpdate();

        // Récupération de l'id du marchand
        ResultSet rs = ps.getGeneratedKeys();
        if (rs.next()) {
            int marchandId = rs.getInt(1);

            // Créer automatiquement son compte
            String numeroCompte = "MM" + m.getTelephone();
            String sqlCompte = "INSERT INTO COMPTE (numero_compte, solde, marchand_id) VALUES (?, 0, ?)";
            try (PreparedStatement ps2 = con.prepareStatement(sqlCompte)) {
                ps2.setString(1, numeroCompte);
                ps2.setInt(2, marchandId);
                ps2.executeUpdate();
            }
        }
        return true;
    } catch (Exception e) {
        System.out.println("Erreur ajout marchand : " + e.getMessage());
        return false;
    }
}

    public Marchand rechercherParNom(String nom) {
    String nomNormalise = nom.trim().toLowerCase();
    
    String sql = "SELECT * FROM MARCHAND WHERE LOWER(TRIM(nom)) = ?";
    try (Connection con = DatabaseConnection.getConnection();
         PreparedStatement ps = con.prepareStatement(sql)) {
        ps.setString(1, nomNormalise);
        ResultSet rs = ps.executeQuery();
        if (rs.next()) {
            Marchand m = new Marchand();
            m.setId(rs.getInt("id"));
            m.setNom(rs.getString("nom"));
            m.setTelephone(rs.getString("telephone"));
            m.setAdresse(rs.getString("adresse"));
            m.setMotDePasse(rs.getString("mot_de_passe"));
            return m;
        }
    } catch (Exception e) {
        System.out.println("Erreur recherche marchand : " + e.getMessage());
    }
    return null;
}

    public List<Marchand> getTousLesMarchands() {
        List<Marchand> liste = new ArrayList<>();
        String sql = "SELECT * FROM MARCHAND";
        try (Connection con = DatabaseConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                Marchand m = new Marchand();
                m.setId(rs.getInt("id"));
                m.setNom(rs.getString("nom"));
                m.setTelephone(rs.getString("telephone"));
                m.setAdresse(rs.getString("adresse"));
                liste.add(m);
            }
        } catch (Exception e) {
            System.out.println("Erreur liste marchands : " + e.getMessage());
        }
        return liste;
    }


    public Marchand rechercherParId(int id) {
    String sql = "SELECT * FROM MARCHAND WHERE id = ?";
    try (Connection con = DatabaseConnection.getConnection();
         PreparedStatement ps = con.prepareStatement(sql)) {
        ps.setInt(1, id);
        ResultSet rs = ps.executeQuery();
        if (rs.next()) {
            Marchand m = new Marchand();
            m.setId(rs.getInt("id"));
            m.setNom(rs.getString("nom"));
            m.setTelephone(rs.getString("telephone"));
            m.setAdresse(rs.getString("adresse"));
            m.setMotDePasse(rs.getString("mot_de_passe"));
            return m;
        }
    } catch (Exception e) {
        System.out.println("Erreur recherche marchand par id : " + e.getMessage());
    }
    return null;
}
}