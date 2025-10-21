package controller;

import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import dao.PostsService;
import model.Posts;

public class PostsController {

    private PostsService postsService = new PostsService();

    public void addPost(String titre, String content, String auteur) {
        Posts post = new Posts(titre, content, auteur);
        try {
            postsService.insert(post);
        } catch (SQLException e) {
            System.err.println("Erreur lors de l'insertion du post : " + e.getMessage());
        }
    }

    public void updatePost(int id, String titre, String content, String auteur) {
        Posts post = new Posts(id, titre, content, auteur);
        try {
            postsService.update(post);
        } catch (SQLException e) {
            System.err.println("Erreur lors de la mise à jour du post : " + e.getMessage());
        }
    }

    public void deletePost(int id) {
        try {
            postsService.delete(id);
        } catch (SQLException e) {
            System.err.println("Erreur lors de la suppression du post : " + e.getMessage());
        }
    }

    public List<Posts> getAllPosts() {
        try {
            return postsService.getAll();
        } catch (SQLException e) {
            System.err.println("Erreur lors de la récupération des posts : " + e.getMessage());
            return new ArrayList<>();
        }
    }

    public Posts getPostById(int id) {
        try {
            return postsService.getById(id);
        } catch (SQLException e) {
            System.err.println("Erreur lors de la récupération du post : " + e.getMessage());
            return null;
        }
    }
}