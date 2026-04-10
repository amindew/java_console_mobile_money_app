package dao;

import database.DatabaseConnection;
import java.sql.*;

public class AdminDAO {

    public boolean connecter(String login, String mdp) {
        String sql = "SELECT * FROM ADMINISTRATEUR WHERE login = ? AND mdp = ?";
        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setString(1, login);
            ps.setString(2, mdp);
            ResultSet rs = ps.executeQuery();
            return rs.next(); 
        } catch (Exception e) {
            System.out.println("Erreur de connexion  : " + e.getMessage());
            return false;
        }
    }
}
