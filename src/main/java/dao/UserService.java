package dao;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import model.User;


public class UserService {

	public static User getUser(String nom) throws SQLException {
	    Connection conn = ConnectionDB.connexion();

	    if (conn == null) {
	        throw new SQLException("Impossible d'établir une connexion à la base de données.");
	    }

	    String requete = "SELECT * FROM users WHERE nom = ?";
	    try (PreparedStatement pstmt = conn.prepareStatement(requete)) {
	        pstmt.setString(1, nom);
	        try (ResultSet result = pstmt.executeQuery()) {
	            if (result.next()) {
	                return new User(result.getString("nom"), result.getString("pwd"), result.getDate("date_creation"));
	            }
	        }
	    } catch (SQLException e) {
	        System.err.println("Erreur lors de l'exécution de la requête : " + e.getMessage());
	        throw e;
	    } finally {
	        conn.close(); // Assurez-vous de fermer la connexion après utilisation.
	    }

	    return null; // Retourne null si aucun utilisateur n'est trouvé.
	}


	
	public static void addUser(User user)throws SQLException{
		Connection conn = ConnectionDB.connexion();

	    if (conn == null) {
	        throw new SQLException("Impossible d'établir une connexion à la base de données.");
	    }

	    String requete = "insert into users(nom,pwd,date_creation) values(?,?,?)";
	    try (PreparedStatement pstmt = conn.prepareStatement(requete)) {
	        pstmt.setString(1, user.getNom());
	        pstmt.setString(2, user.getPwd());
	        pstmt.setDate(3, user.getDate());
	        pstmt.executeUpdate();
	    } catch (SQLException e) {
	        System.err.println("Erreur lors de l'exécution de la requête : " + e.getMessage());
	        throw e;
	    } finally {
	        conn.close(); // Assurez-vous de fermer la connexion après utilisation.
	    }
	    // Retourne null si aucun utilisateur n'est trouvé.
	}
	
}
