package dao;

import model.Posts;
import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class PostsService {

    // Méthode pour insérer un nouveau post
    public void insert(Posts post) throws SQLException {
        String query = "INSERT INTO posts (titre_appreciation, content, auteur) VALUES (?, ?, ?)";
        try (Connection conn = ConnectionDB.connexion();
             PreparedStatement ps = conn.prepareStatement(query)) {

            ps.setString(1, post.getTitreAppreciation());
            ps.setString(2, post.getContent());
            ps.setString(3, post.getAuteur());
            ps.executeUpdate();
            System.out.println("Post inséré avec succès !");
        }
    }

    // Méthode pour mettre à jour un post existant
    public void update(Posts post) throws SQLException {
        String query = "UPDATE posts SET titre_appreciation = ?, content = ?, auteur = ? date_modification= ? WHERE id = ?";
        try (Connection conn = ConnectionDB.connexion();
             PreparedStatement ps = conn.prepareStatement(query)) {

            ps.setString(1, post.getTitreAppreciation());
            ps.setString(2, post.getContent());
            ps.setString(3, post.getAuteur());
            ps.setDate(4, Date.valueOf(LocalDate.now()));
            ps.setInt(5, post.getId());
            ps.executeUpdate();
            System.out.println("Post mis à jour avec succès !");
        }
    }

    // Méthode pour supprimer un post par son ID
    public void delete(int id) throws SQLException {
        String query = "DELETE FROM posts WHERE id = ?";
        try (Connection conn = ConnectionDB.connexion();
             PreparedStatement ps = conn.prepareStatement(query)) {

            ps.setInt(1, id);
            ps.executeUpdate();
            System.out.println("Post supprimé avec succès !");
        }
    }

    // Méthode pour récupérer tous les posts
    public List<Posts> getAll() throws SQLException {
        List<Posts> posts = new ArrayList<>();
        String query = "SELECT * FROM posts";
        try (Connection conn = ConnectionDB.connexion();
             PreparedStatement ps = conn.prepareStatement(query);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                Posts post = new Posts(
                    rs.getString("titre_appreciation"),
                    rs.getString("content"),
                    rs.getString("auteur")
                );
                post.setId(rs.getInt("id"));
                post.setDatePublication(rs.getDate("date_creation"));
                post.setDateModification(rs.getDate("date_modification"));
                posts.add(post);
            }
        }
        return posts;
    }

    // Méthode pour récupérer un post par son ID
    public Posts getById(int id) throws SQLException {
        String query = "SELECT * FROM posts WHERE id = ?";
        try (Connection conn = ConnectionDB.connexion();
             PreparedStatement ps = conn.prepareStatement(query)) {

            ps.setInt(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    Posts post = new Posts(
                        rs.getString("titre_appreciation"),
                        rs.getString("content"),
                        rs.getString("auteur")
                    );
                    post.setId(rs.getInt("id"));
                    post.setDatePublication(rs.getDate("date_creation"));
                    post.setDateModification(rs.getDate("date_modification"));
                    return post;
                }
            }
        }
        return null; // Retourne null si aucun post n'est trouvé.
    }
}