package dao;

import database.DatabaseConnection;
import model.Operation;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class OperationDAO {

    

    public boolean enregistrer(Operation op) {
        String sql = "INSERT INTO OPERATION (type_operation, montant, frais, compte_source, compte_destination, marchand) VALUES (?,?,?,?,?,?)";
        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, op.getTypeOperation());
            ps.setDouble(2, op.getMontant());
            ps.setDouble(3, op.getFrais());
            ps.setString(4, op.getCompteSource());
            ps.setString(5, op.getCompteDestination());
            ps.setString(6, op.getMarchand());
            ps.executeUpdate();
            return true;
        } catch (Exception e) {
            System.out.println("Erreur lors de l'enregistrement de l'opération : " + e.getMessage());
            return false;
        }
    }

    public List<Operation> getToutesLesOperations() {
        List<Operation> liste = new ArrayList<>();
        String sql = "SELECT * FROM OPERATION ORDER BY date_operation DESC";
        try (Connection con = DatabaseConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {
            while (rs.next()) {
                Operation op = new Operation();
                op.setId(rs.getInt("id"));
                op.setTypeOperation(rs.getString("type_operation"));
                op.setMontant(rs.getDouble("montant"));
                op.setDateOperation(rs.getString("date_operation"));
                op.setCompteSource(rs.getString("compte_source"));
                op.setCompteDestination(rs.getString("compte_destination"));
                op.setMarchand(rs.getString("marchand"));
                op.setFrais(rs.getDouble("frais"));
                liste.add(op);
            }
        } catch (Exception e) {
            System.out.println("Erreur lors de l'affichage de la liste des opérations : " + e.getMessage());
        }
        return liste;
    }

    public List<Operation> getOperationsParDate(String date) {
    List<Operation> liste = new ArrayList<>();
    String sql = "SELECT * FROM OPERATION WHERE DATE(date_operation) = ? ORDER BY date_operation DESC";
    try (Connection con = DatabaseConnection.getConnection();
         PreparedStatement ps = con.prepareStatement(sql)) {
        ps.setString(1, date);
        ResultSet rs = ps.executeQuery();
        while (rs.next()) {
            Operation op = new Operation();
            op.setId(rs.getInt("id"));
            op.setTypeOperation(rs.getString("type_operation"));
            op.setMontant(rs.getDouble("montant"));
            op.setDateOperation(rs.getString("date_operation"));
            op.setCompteSource(rs.getString("compte_source"));
            op.setCompteDestination(rs.getString("compte_destination"));
            op.setMarchand(rs.getString("marchand"));
                op.setFrais(rs.getDouble("frais"));
            liste.add(op);
        }
    } catch (Exception e) {
        System.out.println("Erreur : " + e.getMessage());
    }
    return liste;
}

    public List<Operation> getOperationsParCompte(String numero) {
        List<Operation> liste = new ArrayList<>();
        String sql = "SELECT * FROM OPERATION WHERE compte_source = ? OR compte_destination = ? ORDER BY date_operation DESC";
        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, numero);
            ps.setString(2, numero);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Operation op = new Operation();
                op.setId(rs.getInt("id"));
                op.setTypeOperation(rs.getString("type_operation"));
                op.setMontant(rs.getDouble("montant"));
                op.setDateOperation(rs.getString("date_operation"));
                op.setCompteSource(rs.getString("compte_source"));
                op.setCompteDestination(rs.getString("compte_destination"));
                op.setMarchand(rs.getString("marchand"));
                op.setFrais(rs.getDouble("frais"));
                liste.add(op);
            }
        } catch (Exception e) {
            System.out.println("Erreur lors de l'affichage de la liste : " + e.getMessage());
        }
        return liste;
    }

    public List<Operation> getOperationsParCompteEtDate(String numero, String date) {
        List<Operation> liste = new ArrayList<>();
        String sql = "SELECT * FROM OPERATION WHERE (compte_source = ? OR compte_destination = ?) AND DATE(date_operation) = ? ORDER BY date_operation DESC";
        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, numero);
            ps.setString(2, numero);
            ps.setString(3, date);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                Operation op = new Operation();
                op.setId(rs.getInt("id"));
                op.setTypeOperation(rs.getString("type_operation"));
                op.setMontant(rs.getDouble("montant"));
                op.setDateOperation(rs.getString("date_operation"));
                op.setCompteSource(rs.getString("compte_source"));
                op.setCompteDestination(rs.getString("compte_destination"));
                op.setMarchand(rs.getString("marchand"));
                op.setFrais(rs.getDouble("frais"));
                liste.add(op);
            }
        } catch (Exception e) {
            System.out.println("Erreur recherche operations par date : " + e.getMessage());
        }
        return liste;
    }
}
